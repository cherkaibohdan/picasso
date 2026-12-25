import test from 'node:test';
import assert from 'node:assert/strict';
import {parse,render} from '../docs/js/engine.js';
import {presets} from '../docs/js/presets.js';
import {generateEquation} from '../docs/js/generator.js';

const pixel = (source, saved) => [...render(parse(source,saved).root,1)].slice(0,3);

test('Assignments capture the expression and reuse it at each coordinate', () => {
  const {bindings} = parse('r = x*x + y*y');
  const {root} = parse('r/2',bindings);
  assert.deepEqual([...render(root,2)],[
    255,255,255,255, 191,191,191,255,
    191,191,191,255, 127,127,127,255
  ]);
  const later = parse('r = 0.5\ns = r\nr = 0',bindings);
  assert.deepEqual(pixel('s',later.bindings),[191,191,191]);
  assert.deepEqual(pixel('r',bindings),[255,255,255]);
});

test('Operators honor precedence, clamping and the Java division fallback', () => {
  assert.deepEqual(pixel('[0.5+0.25*2, 0.5^2, 1/0]'),[255,159,127]);
  assert.deepEqual(pixel('wrap([1.5,-1.5,3])'),[63,191,255]);
  assert.deepEqual(pixel('![-1,0,1]'),[255,127,0]);
});

test('Zoom samples a smaller region of the same expression', () => {
  const {root} = parse('[x,y,1]');
  assert.deepEqual([...render(root,1,{x:0.5,y:-0.5,zoom:2})],[127,0,255,255]);
});

test('Incorrect input is rejected without executing arbitrary JavaScript', () => {
  for(const source of ['','x = 0.1','y=1','r =','cos(,1)','[1,0]','mandelbrot(x)',
    'mandelbrot(1001)','sin(x); foo()','window.location','toString()','unknown']) {
    assert.throws(()=>parse(source),source);
  }
});

test('Shared assignments do not grow exponentially when referenced twice', () => {
  let source = 'a = 0.125';
  for(let i=0;i<40;i++) source += '\na = (a+a)/2';
  assert.deepEqual(pixel(source),[143,143,143]);
});

test('Random equations produce varied, self-contained images with no consecutive shape repeats', () => {
  let state = 390;
  const random = () => (state = (Math.imul(1664525,state)+1013904223) >>> 0) / 4294967296;
  const images = new Set();
  let previous;
  for (let i=0; i<120; i++) {
    const equation = generateEquation(previous,random);
    assert.notEqual(equation.shape,previous);
    previous = equation.shape;
    const source = equation.formula(equation.initial);
    const parsed = parse(source);
    assert.equal(parsed.assigned.size,0);
    const pixels = render(parsed.root,24);
    const red = pixels.filter((_,j) => j%4 === 0);
    assert.ok(Math.max(...red) - Math.min(...red) > 50, source);
    images.add(pixels.join(','));
  }
  assert.equal(images.size,120);
});

test('Changing spacing keeps the generated formula stable and restoring it reproduces the pixels', () => {
  for (const rng of [() => 0, () => 0.51, () => 0.99999]) {
    const equation = generateEquation(null,rng);
    const source = equation.formula(equation.initial);
    const baseline = render(parse(source).root,32);
    for (const spacing of [equation.min,equation.max]) {
      const changed = equation.formula(spacing);
      assert.equal(changed,source.replace('/'+equation.initial+' + [','/'+spacing+' + ['));
      assert.notDeepEqual(render(parse(changed).root,32),baseline);
    }
    assert.equal(equation.formula(equation.initial),source);
    assert.deepEqual(render(parse(source).root,32),baseline);
  }
});

const samples = {Ripple:[203,211,219],Rings:[254,164,0],Fractal:[253,176,117],Noise:[211,31,110],Weave:[114,221,90]};
for (const p of presets) {
  test(p.name+' renders at the start, end and default slider positions', () => {
    for(const n of [p.min,p.initial,p.max]){
      const data = render(parse(p.formula(n)).root,32);
      const offset=(8*32+17)*4;
      assert.equal(data.length,32*32*4);
      if (n===p.initial) assert.deepEqual([...data.slice(offset,offset+3)], samples[p.name]);
    }
  });
}
