export const presets = [
  {
    name: 'Ripple', label: 'Band spacing', min: 0.12, max: 0.9, step: 0.01, initial: 0.44,
    formula: n => 't = y/0.16 + sin(x/0.32 + cos(y/0.3))/0.3\ncos(t/' + n + ' + [1,0,-0.7]) - [0,0.34,0]'
  },
  {
    name: 'Rings', label: 'Ring spacing', min: 0.01, max: 0.12, step: 0.001, initial: 0.04,
    formula: n => 'r = x*x + y*y\ncos(r/' + n + ' + [0,1,0])*[1,0.6,-1]'
  },
  {
    name: 'Fractal', label: 'Iterations', min: 12, max: 400, step: 1, initial: 80,
    formula: n => 'mandelbrot(' + n + ')'
  },
  {
    name: 'Noise', label: 'Color scale', min: 0.03, max: 0.6, step: 0.01, initial: 0.16,
    formula: n => 'sin(perlinColor(x/0.5,y/0.5)/' + n + ')'
  },
  {
    name: 'Weave', label: 'Grid spacing', min: 0.025, max: 0.25, step: 0.005, initial: 0.09,
    formula: n => 'u = sin(x/' + n + ' + [0,1,-1])\nv = cos(y/' + n + ' + [1,0,-1])\nu * v'
  }
];
