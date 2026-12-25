import { parse, render } from './engine.js';
import { presets } from './presets.js';
import { generateEquation } from './generator.js';

const $ = id => document.getElementById(id);
const art = $('art'), code = $('code'), slider = $('amount');
const editorPaint = $('paint');
const initialView = () => ({x:0, y:0, zoom:1});
let view = initialView(), bindings = new Map(), root, selected, previousShape;
let worker, timer, busyTimer;
const saved = new Map();
const recent = new Map();
const resolution = 1024;
const touch = matchMedia('(pointer: coarse)').matches;
if (touch) $('hint').textContent = 'Tap the image to zoom in';
if (/Mac|iPad|iPhone/.test(navigator.platform)) $('shortcut').textContent = '⌘ ↵';

function draw(canvas, pixels, size) {
  if (canvas.width !== size) canvas.width = canvas.height = size;
  canvas.getContext('2d').putImageData(new ImageData(pixels,size,size),0,0);
}

function refresh() {
  clearTimeout(timer);
  clearTimeout(busyTimer);
  worker?.terminate();
  $('save').disabled = true;
  $('scale').textContent = (view.zoom * 100) + '%';
  $('out').disabled = $('reset').disabled = view.zoom === 1;
  $('in').disabled = view.zoom >= 16384;
  art.style.cursor = $('in').disabled ? 'default' : 'zoom-in';
  busyTimer = setTimeout(() => { $('busy').hidden = false; },300);
  const finish = pixels => {
    clearTimeout(busyTimer);
    $('busy').hidden = true;
    draw(art,pixels,resolution);
    $('save').disabled = false;
    worker?.terminate();
  };
  // Render a small preview first. Cancel obsolete work while dragging the slider.
  draw(art,render(root,192,view),192);
  timer = setTimeout(() => {
    function fallback() {
      worker?.terminate();
      finish(render(root,resolution,view));
    }
    try {
      worker = new Worker(new URL('./worker.js',import.meta.url),{type:'module'});
      worker.onmessage = ({data}) => finish(data.pixels);
      worker.onerror = fallback;
      worker.postMessage({root,size:resolution,view});
    } catch { fallback(); }
  },100);
}

function zoom(factor, u=0.5, v=0.5) {
  const z = Math.max(1,Math.min(16384,view.zoom*factor));
  if (!root || z === view.zoom) return;
  const bound = 1-1/z;
  const center = (pos, f) => Math.max(-bound,Math.min(bound,pos+(2*f-1)/view.zoom));
  view = {x:center(view.x,u), y:center(view.y,v), zoom:z};
  refresh();
}
function position(e) {
  const box = art.getBoundingClientRect();
  return [(e.clientX-box.left)/box.width,(e.clientY-box.top)/box.height];
}
art.onclick = e => zoom(e.shiftKey ? 0.5 : 2, ...position(e));
art.oncontextmenu = e => { e.preventDefault(); zoom(0.5); };
art.onkeydown = e => {
  if (['Enter',' ','+','-','='].includes(e.key)) {
    e.preventDefault();
    zoom(e.key === '-' ? 0.5 : 2);
  }
};
art.onpointermove = e => {
  if (e.pointerType === 'touch') return;
  const [u,v] = position(e);
  const value = (p,t) => (p + (2*t-1)/view.zoom).toFixed(3);
  $('coords').textContent = 'x ' + value(view.x,u) + '  y ' + value(view.y,v);
};
art.onpointerleave = () => { $('coords').textContent = '1024 × 1024'; };
$('in').onclick = () => zoom(2);
$('out').onclick = () => zoom(0.5);
$('reset').onclick = () => zoom(1/view.zoom);

function rememberFormula() {
  const source = code.value.trim();
  recent.delete(source);
  recent.set(source, {preset:selected, amount:slider.valueAsNumber});
  if (recent.size > 20) recent.delete(recent.keys().next().value);
}

function updateHistory() {
  const menu = $('history');
  menu.length = 1;
  function addGroup(label, items, showControls=false) {
    if (!items.length) return;
    const group = document.createElement('optgroup');
    group.label = label;
    for (const text of items) {
      const control = showControls && recent.get(text);
      const prefix = control?.preset ? control.preset.name + ' ' + control.amount + ' · ' : '';
      const short = prefix + text.replaceAll('\n','  ·  ');
      group.append(new Option(short.length > 52 ? short.slice(0,49)+'…' : short, text));
    }
    menu.add(group);
  }
  addGroup('Assignments', [...saved.values()].reverse());
  addGroup('Recent expressions', [...recent.keys()].reverse(), true);
  menu.selectedIndex = 0;
}

function run(remember=true) {
  try {
    const source = code.value.trim();
    const result = parse(source,bindings);
    root = result.root;
    bindings = result.bindings;
    for (const [key,line] of result.assigned) saved.set(key,line);
    if (remember) rememberFormula();
    updateHistory();
    $('feedback').textContent = '';
    refresh();
  } catch (e) {
    $('feedback').textContent = e.message;
  }
}

// Mirror text for highlighting without treating user input as HTML.
function highlight() {
  const fragments = document.createDocumentFragment();
  const tokens = code.value.match(/[a-zA-Z][a-zA-Z0-9_]*|\d*\.?\d+|[^a-zA-Z0-9.]+|\./g) || [];
  tokens.forEach((part,i) => {
    const span = document.createElement('span');
    if (/^[a-zA-Z]/.test(part)) span.className = /^\s*\(/.test(tokens[i+1]) ? 'fn' : 'id';
    else if (/\d/.test(part)) span.className = 'num';
    span.textContent = part;
    fragments.append(span);
  });
  editorPaint.replaceChildren(fragments,document.createTextNode('\n'));
  code.onscroll();
}
code.onscroll = () => {
  editorPaint.scrollTop = code.scrollTop;
  editorPaint.scrollLeft = code.scrollLeft;
};
function setCode(text) {
  code.value = text;
  code.scrollTop = 0;
  highlight();
}
function selectPreset(preset) {
  selected = preset;
  $('adjust').hidden = !preset;
  for (const [i,btn] of [...$('presets').children].entries()) {
    btn.setAttribute('aria-pressed',String(presets[i] === preset));
  }
}
function adjust(remember) {
  const preset = selected;
  const n = slider.valueAsNumber;
  slider.style.setProperty('--fill', ((n-preset.min)/(preset.max-preset.min)*100)+'%');
  $('value').textContent = String(n);
  setCode(preset.formula(n));
  run(remember);
}
function choose(preset,n=preset.initial) {
  view = initialView();
  if (preset.shape) previousShape = preset.shape;
  selectPreset(preset);
  const {label,min,max,step} = preset;
  $('parameter').textContent = label;
  Object.assign(slider,{min,max,step,value:n});
  adjust(true);
}
slider.oninput = () => adjust(false);
slider.onchange = () => {
  rememberFormula();
  updateHistory();
};
code.oninput = () => {
  selectPreset(null);
  highlight();
  $('feedback').textContent = '';
};
code.onkeydown = e => {
  if ((e.metaKey || e.ctrlKey) && e.key === 'Enter') {
    e.preventDefault();
    run();
  }
};
$('run').onclick = () => run();
$('history').onchange = e => {
  const formula = e.target.value;
  if (!formula) return;
  const entry = recent.get(formula);
  if (entry?.preset) return choose(entry.preset,entry.amount);
  view = initialView();
  selectPreset(null);
  setCode(formula);
  run();
};
$('shuffle').onclick = () => {
  const alternatives = presets.filter(p => p !== selected);
  const preset = alternatives[Math.floor(Math.random()*alternatives.length)];
  const {min,max} = preset;
  choose(preset, min + (max-min)*(0.08+0.76*Math.random()));
};
$('generate').onclick = () => choose(generateEquation(previousShape));
$('guide').onclick = () => $('help').showModal();
$('save').onclick = () => {
  art.toBlob(blob => {
    if (!blob) { $('feedback').textContent='Could not export the image. Try rendering again.'; return; }
    const a = document.createElement('a');
    a.download = 'picasso-' + (selected?.name.toLowerCase() || 'custom') + '.png';
    a.href = URL.createObjectURL(blob);
    a.click();
    setTimeout(() => URL.revokeObjectURL(a.href),10000);
  },'image/png');
};

presets.forEach(preset => {
  const button = document.createElement('button');
  button.className = 'preset';
  const swatch = document.createElement('canvas');
  swatch.setAttribute('aria-hidden','true');
  draw(swatch,render(parse(preset.formula(preset.initial)).root,144),144);
  button.append(swatch,preset.name);
  button.onclick = () => choose(preset);
  $('presets').append(button);
});
choose(presets[0]);
