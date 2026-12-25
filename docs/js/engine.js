// Browser subset of the Picasso language. Only the grammar below can run.
import { noise } from './noise.js';

const finite = n => Number.isFinite(n) ? n : 0;
const clamp = x => Math.min(1, Math.max(-1, x));
const unary = new Map(Object.entries({
  sin: Math.sin, cos: Math.cos, tan: Math.tan, atan: Math.atan,
  abs: Math.abs, exp: Math.exp, log: x => Math.log(Math.abs(x)),
  floor: Math.floor, ceil: Math.ceil, clamp, '!': x => -x,
  wrap: x => Math.abs(x) <= 1 ? x : Math.sign(x) * (1 - ((1 - Math.abs(x)) % 2 + 2) % 2)
}));
const binary = new Map(Object.entries({
  '+': (a,b) => a+b, '-': (a,b) => a-b, '*': (a,b) => a*b,
  '/': (a,b) => finite(a/b), '^': (a,b) => finite(Math.pow(a,b)), '%': (a,b) => finite(a%b)
}));
const arities = new Map([
  ...Array.from(unary.keys(), n => [n,1]), ['perlinColor',2], ['perlinBW',2],
  ['rgbToYCrCb',1], ['yCrCbToRGB',1], ['random',0], ['mandelbrot',0]
]);
const aliases = new Map([['rings','sin(x*x + y*y)'], ['checker','floor(x*y)'], ['waves','sin(x)+sin(y)']]);
const priority = new Map([['+',1],['-',1],['*',2],['/',2],['%',2],['^',3]]);
const literal = value => ({op:'literal', value, args:[]});
const number = /^\d*\.?\d+$/;
const name = /^[a-zA-Z][a-zA-Z0-9_]*$/;

// Bind names to expression trees. A later reassignment keeps older formulas intact.
export function parse(source, saved = new Map()) {
  if (source.length > 1500) throw Error('Use at most 1,500 characters.');
  const bindings = new Map(saved);
  const variables = new Map(['x','y'].map(op => [op, {op, args:[]}]));
  const assigned = new Map();
  let root;
  for (const line of source.split('\n').map(s => s.trim()).filter(Boolean)) {
    const text = aliases.get(line.toLowerCase()) ?? line;
    const tokens = text.match(/[a-zA-Z][a-zA-Z0-9_]*|\d*\.?\d+|[^\s]/g);
    if (tokens.length > 240) throw Error('Simplify this line or name part of the expression.');
    let i = 0;
    const accept = t => tokens[i] === t && ++i;
    function need(t) {
      if (!accept(t)) throw Error('Expected “' + t + '” near ' + (tokens[i] ?? 'the end of the line') + '.');
    }
    function atom() {
      const op = tokens[i++];
      if (!op) throw Error('Finish the expression with a value.');
      if (op === '(') {
        const inside = expression();
        need(')');
        return inside;
      }
      if (op === '!' || op === '-') return {op:'!', args:[atom()]};
      if (op === '+') return atom();
      if (op === '[') {
        const args = [expression()];
        need(','); args.push(expression()); need(','); args.push(expression()); need(']');
        return {op:'rgb',args};
      }
      if (number.test(op)) return literal([+op,+op,+op]);
      if (!name.test(op)) throw Error('Unexpected “' + op + '”. Try a number, x or y.');
      if (accept('(')) {
        if (!arities.has(op)) throw Error('Unknown function “' + op + '”. See the guide for supported functions.');
        if (op === 'mandelbrot') {
          const value = tokens[i] === ')' ? 1000 : Math.round(Number(tokens[i++]));
          if (!(value >= 1 && value <= 1000)) throw Error('Use between 1 and 1,000 Mandelbrot iterations.');
          need(')');
          return {op, value, args:[]};
        }
        const args = [];
        for (let n=0; n<arities.get(op); n++) {
          if (n) need(',');
          args.push(expression());
        }
        need(')');
        if (op === 'random') return literal(Array.from({length:3}, () => Math.random()*2-1));
        return {op, args};
      }
      if (variables.has(op)) return variables.get(op);
      if (bindings.has(op)) return bindings.get(op);
      throw Error('Define “' + op + '” before using it.');
    }
    function expression(min = 1) {
      let node = atom();
      while (priority.get(tokens[i]) >= min) {
        const op = tokens[i++];
        node = {op, args:[node, expression(priority.get(op)+1)]};
      }
      return node;
    }
    const key = tokens[1] === '=' ? tokens[0] : null;
    if (key) {
      if (!name.test(key) || variables.has(key) || arities.has(key) || aliases.has(key.toLowerCase()))
        throw Error('Choose a variable name other than a coordinate, preset or function.');
      i = 2;
    }
    root = expression();
    if (i !== tokens.length) throw Error('Unexpected “' + tokens[i] + '”. Check for a missing operator.');
    if (key) {
      bindings.set(key,root);
      assigned.set(key,line);
    }
  }
  if (!root) throw Error('Enter an expression or pick a preset.');
  const seen = new Set();
  function visit(node) {
    if (seen.has(node)) return;
    seen.add(node);
    if (seen.size > 180) throw Error('This expression is too complex. Try a shorter formula.');
    node.args.forEach(visit);
  }
  visit(root);
  return {root, bindings, assigned};
}

function mandelbrot(out, x, y, limit) {
  const cx = -2 + (x+1)/2 * 2.47;
  const cy = -1.12 + (y+1)/2 * 2.24;
  let a=0, b=0, n=0;
  // Points inside the main cardioid and period-two bulb never escape.
  const q = (cx-0.25)**2 + cy*cy;
  if (q*(q + cx-0.25) < 0.25*cy*cy || (cx+1)**2 + cy*cy < 0.0625) n=limit;
  while (a*a+b*b <= 4 && n<limit) {
    const next = a*a - b*b + cx;
    b = 2*a*b + cy;
    a = next;
    n++;
  }
  if (n === limit) {
    out[0]=out[1]=out[2]=-1;
  } else {
    const t = n/limit;
    out[0]=Math.cos(0.5*Math.PI*t);
    out[1]=Math.sin(10*Math.PI*t);
    out[2]=Math.cos(6*Math.PI*t);
  }
}

// Compile nodes once per frame. Share intermediate RGB buffers between pixels.
function evaluator(root) {
  const cache = new Map(), steps = [];
  function build(node) {
    if (cache.has(node)) return cache.get(node);
    const [a,b,c] = node.args.map(build);
    const {op,value} = node;
    const out = op === 'literal' ? value : [0,0,0];
    cache.set(node,out);
    if (unary.has(op)) {
      const f = unary.get(op);
      steps.push(() => { for(let i=0;i<3;i++) out[i]=f(a[i]); });
    } else if (binary.has(op)) {
      const f = binary.get(op);
      steps.push(() => { for(let i=0;i<3;i++) out[i]=f(a[i],b[i]); });
    } else switch (op) {
      case 'literal': break;
      case 'x': steps.push(x => {out[0]=out[1]=out[2]=x;}); break;
      case 'y': steps.push((x,y) => {out[0]=out[1]=out[2]=y;}); break;
      case 'rgb': steps.push(() => {out[0]=a[0];out[1]=b[1];out[2]=c[2];}); break;
      case 'mandelbrot': steps.push((x,y) => mandelbrot(out,x,y,value)); break;
      case 'perlinBW': steps.push(() => {out[0]=out[1]=out[2]=noise(a[0]+b[0],a[1]+b[1],a[2]+b[2]);}); break;
      case 'perlinColor': steps.push(() => {
        out[0]=noise(a[0]+0.3,b[0]+0.3,0);
        out[1]=noise(a[1]-0.8,b[1]-0.8,0);
        out[2]=noise(a[2]+0.1,b[2]+0.1,0);
      }); break;
      case 'rgbToYCrCb': steps.push(() => {
        out[0]=a[0]*0.2989+a[1]*0.5866+a[2]*0.1145;
        out[1]=-a[0]*0.1687-a[1]*0.3312+a[2]*0.5;
        out[2]=a[0]*0.5-a[1]*0.4183-a[2]*0.0816;
      }); break;
      case 'yCrCbToRGB': steps.push(() => {
        out[0]=a[0]+a[2]*1.4022;
        out[1]=a[0]-a[1]*0.3456-a[2]*0.7145;
        out[2]=a[0]+a[1]*1.771;
      }); break;
      default: throw Error('Unsupported operation.');
    }
    return out;
  }
  const result = build(root);
  return (x,y) => {
    for (let j=0;j<steps.length;j++) steps[j](x,y);
    return result;
  };
}

export function render(root, size, {x=0,y=0,zoom=1} = {}) {
  const sample = evaluator(root), pixels = new Uint8ClampedArray(size*size*4);
  let offset=0;
  for (let row=0;row<size;row++) {
    const py = y + (2*row/size-1)/zoom;
    for (let col=0;col<size;col++) {
      const color = sample(x+(2*col/size-1)/zoom,py);
      for (let k=0;k<3;k++) pixels[offset++] = Math.floor((clamp(color[k])+1)*127.5);
      pixels[offset++]=255;
    }
  }
  return pixels;
}
