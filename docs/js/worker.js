import { render } from './engine.js';

self.onmessage = ({data: {root, size, view}}) => {
  const pixels = render(root, size, view);
  self.postMessage({size, pixels}, [pixels.buffer]);
};
