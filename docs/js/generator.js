// Generate source in Picasso's grammar. All randomness is resolved up front,
// so editing, zooming and recalling the same equation reproduce the same image.
const shapes = [
  ({u,v,wave,a,b}) => `${wave}(${u}/${a}) + cos(${v}/${b})`,
  ({u,v,wave,a,b}) => `${wave}(${u}/${a}) * sin(${v}/${b})`,
  ({u,v,wave,a,b}) => `${u} + ${wave}(${v}/${a} + cos(${u}/${b}))*0.5`,
  ({u,wave,a,b}) => `x*x + y*y + ${wave}(${u}/${a})*${b}`,
  ({u,v,wave,a,b}) => `x*y + ${wave}(${u}/${a})*cos(${v}/${b})*0.3`,
  ({u,v,wave,a,b}) => `abs(${u}) + abs(${v}) + ${wave}(x*y/${a})*${b}`,
  ({u,wave,a,b}) => `${wave}((x*x + y*y)/${a}) + cos(${u}/${b})`,
  ({u,v,a,b}) => `perlinColor(${u}/${a}, ${v}/${b})`,
  ({a,b}) => `x*x + y*y + cos(atan(y/x)/0.1)*${a}*(x*x+y*y)^0.5 + x*${b}`,
  ({u,v,a,b,wave}) => `${wave}(${u}/${a} + ${v}*${v}/${b}) + ${v}`,
  ({a,b,wave}) => `${wave}(atan(y/x)/0.25 + (x*x+y*y)/${a})*${b} + x*x+y*y`,
  ({u,v,a,b,wave}) => `abs(${wave}(${u}/${a})) - abs(cos(${v}/${b}))`,
  ({u,v,a,b}) => `abs(wrap(${u}/${a})) + abs(wrap(${v}/${b}))`
];

export function generateEquation(previousShape, random = Math.random) {
  const pick = list => list[Math.floor(random()*list.length)];
  const between = (min,max) => Number((min + random()*(max-min)).toFixed(2));
  const shape = pick(shapes.filter(fn => fn !== previousShape));
  const [u,v] = pick([
    ['x','y'], ['y','x'], ['(x+y)','(x-y)'], ['(x-y)','(x+y)'],
    ['(x+y*0.5)','(y-x*0.5)'], ['(x*x-y*y)','(x*y)']
  ]);
  const base = shape({u,v, wave:pick(['cos','sin']), a:between(0.14,0.48), b:between(0.13,0.43)});
  const field = random() < 0.3 ? base + ` + ${pick(['sin','cos'])}(x*y/${between(0.08,0.28)})*0.25` : base;
  const wave = pick(['sin','cos']);
  const order = pick([[0,1,2],[1,0,2],[2,1,0],[0,2,1],[1,2,0],[2,0,1]]);
  const rgb = values => '[' + order.map(i => values[i]).join(',') + ']';
  const phase = rgb([between(0.6,1),0,-between(0.55,1)]);
  const color = pick([
    ' - ' + rgb([0,between(0.22,0.56),0]),
    ' * ' + rgb([1,between(0.55,0.95),-1]),
    ' + ' + rgb([0,between(0.15,0.4),0]),
    ' - ' + rgb([between(0.05,0.4),0,between(0.24,0.5)])
  ]);
  return {
    name:'Random', shape, label:'Pattern spacing', min:0.04, max:0.45, step:0.01,
    initial:between(0.08,0.26),
    formula: spacing => `${wave}((${field})/${spacing} + ${phase})${color}`
  };
}
