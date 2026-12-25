# Picasso

**[Try it in your browser ↗](https://cherkaibohdan.github.io/picasso/)**

Picasso is a Java desktop app that turns mathematical expressions into images. Write a formula for the color at `(x, y)`, then zoom into the result to explore it at a finer scale.

Click **Random equation** in the browser demo to generate a new image and see the formula behind it. Adjust the spacing, edit the expression or use **History** to revisit a favorite. The demo runs in JavaScript. The Java desktop app also supports image inputs and expression files.

<p align="center">
  <img src="docs/images/rings.png" width="32%" alt="Concentric amber and blue rings that tighten toward the edges">
  <img src="docs/images/mandelbrot.png" width="32%" alt="Black Mandelbrot set surrounded by bands of red, cream and pink">
  <img src="docs/images/perlin.png" width="32%" alt="Interlocking ribbons of color generated with Perlin noise">
</p>

*From left to right, Picasso rendered these images at 512 × 512 pixels using the expressions below.*

## Run locally

Use a desktop JDK with Swing. Tested with **JDK 21** on macOS. The application has no external runtime dependencies.

```sh
git clone https://github.com/cherkaibohdan/picasso.git
cd picasso
mkdir -p bin
find src/picasso -name '*.java' > bin/sources.txt
javac -encoding UTF-8 -d bin @bin/sources.txt
java -cp bin picasso.Main
```

In an IDE, mark `src` as the source folder and run [`picasso.Main`](src/picasso/Main.java). Keep the working directory at the repository root so Picasso can load its [function and operator definitions](conf/).

## Recreate the gallery

Enter each expression in the text field and press **Enter** or click **Evaluate**. For the rings, evaluate the two lines separately in the same session.

| Image | Expression |
| --- | --- |
| Rings | `r = x*x + y*y`<br>`cos(r/0.04 + [0,1,0])*[1,0.6,-1]` |
| Mandelbrot set | `mandelbrot(80)` |
| Perlin noise | `sin(perlinColor(x/0.5,y/0.5)/0.16)` |

Try changing `0.04` to `0.02` in the rings expression. The bands get closer together. The three values in each bracket control the red, green and blue channels independently.

- **Explore a fractal.** Left-click near the boundary of the Mandelbrot set to zoom in. Right-click to zoom out. **Reset Zoom** restores the original view. Try `mandelbrot()` for the default 1,000 iterations and compare it with [a deep zoom](images/mandelbrot1000_1638400zoom.jpg).
- **Reuse an expression.** Press ↑ or ↓ to browse history, or choose a named assignment from the dropdown to edit it. The names `x` and `y` are reserved for coordinates.
- **Explore the examples.** Type `rings`, `checker` or `waves` for a preset. Use **Open** to load an [example file](expressions/) and **Save** to export the rendered image.

## How the interpreter works

1. [`ExpressionTreeGenerator`](src/picasso/parser/ExpressionTreeGenerator.java) tokenizes the input and converts infix notation to postfix so operators follow the correct precedence.
2. [`SemanticAnalyzer`](src/picasso/parser/SemanticAnalyzer.java) builds an expression tree from the token stack. An assignment stores the tree under a name, so `r` in the first example still evaluates to a different squared distance at each point.
3. [`Evaluator`](src/picasso/view/commands/Evaluator.java) maps each pixel to a coordinate in the current view and evaluates the tree to obtain its RGB color. Zooming changes the coordinate range and recomputes every pixel, revealing new detail along a fractal boundary.

## My contributions

I’m **Bohdan Cherkai**, one of the five developers on this project. I worked on the language and its integration with the Swing interface.

- Implemented [assignment parsing](src/picasso/parser/AssignmentAnalyzer.java) and extended [identifier lookup](src/picasso/parser/IdentifierAnalyzer.java) to support reusable expressions while protecting the coordinate names.
- Built the [assignment dropdown](src/picasso/view/Frame.java) so users can recall a definition and replace it by assigning a new expression to the same name.
- Implemented [division](src/picasso/parser/language/expressions/Division.java) and [tangent](src/picasso/parser/language/expressions/Tan.java) for RGB values and wrote tests for [assignments](src/tests/AssignmentAnalyzerTests.java), [addition](src/tests/AdditionTests.java) and [tangent](src/tests/TanTests.java).

## Tests

The [test suite](src/tests/) contains **200 tests**. To run it in an IDE, add JUnit Jupiter 5 and JUnit 4 to the test classpath, then run the `tests` package with JUnit 5 from the repository root. [`RandomTests`](src/tests/RandomTests.java) uses a JUnit 4 assertion.

## Team and origins

**Bohdan Cherkai, Leon Hoang, Philip Kwan, Simon Lopez-Trujillo and Rihards Paradnieks** developed Picasso for CSCI 209, Software Development, at Washington and Lee University in Fall 2025.

The team extended course starter code provided by Professor Sara Sprenkle. The project originated at Duke University and includes work by Robert C. Duvall.
