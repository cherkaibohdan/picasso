[![Review Assignment Due Date](https://classroom.github.com/assets/deadline-readme-button-22041afd0340ce965d47ae6ef1cefeee28c7c493a6346c4f15d667ab976d596c.svg)](https://classroom.github.com/a/n4JhxjZ1)
# Authors: 
Bohdan Cherkai, Leon Hoang, Philip Kwan, Simon Lopez-Trujillo, Rihards Paradnieks  

# Picasso

An application that allows the user to create expressions that
evaluate to colors and then eventually to images.

The given code base is a good start, but it is sparsely documented
(document each method/part after you understand what it's doing), and,
as your application grows, you may need to refactor.

See the specification for Picasso on the course web site.

## Extension 1: Move through history using up and down arrow keys

Allow users to use the up and down arrows to move through the history of expressions.


## Extension 2: Allow users to generate images based on selected set of string

 This extension lets the user type a short keyword rather than writing a full Picasso expression.
   These keywords below will produce the following outputs:
   <ul>
       <li><strong>rings</strong>: creates a ripple pattern that is circular</li>
       <li><strong>checker</strong>:  makes a blocky checkerboard</li>
       <li><strong>waves</strong>: draws horizontal and vertical waves</li>
   </ul>
   
## Extension 3: Mandelbrot set generation

Added a new built-in function to the Picasso language:

- Use expression `mandelbrot()` to call the standard Mandelbrot set with default iteration count - 1000.
- Use expression `mandelbrot(number)`, where number is used as maximum iteration count.
	- The argument number must be a number literal (not an expression or variable; it can be a 
	double, but is rounded and cast to an int, e.g., `mandelbrot(80.2)` rounded to 80 iterations. 
- If the argument is not a number literal, e.g. an expression like `mandelbrot(x)`, will result in a ParseException: Extra operands without operators or functions.
- Can use `mandelbrot()` and use it to create different expressions, e.g. `x^mandelbrot()` or `perlinColor(x, mandelbrot(20)*y)`.

**Example using default** `mandelbrot()`:

![Mandelbrot](/images/mandelbrot1000.jpg)

## Extension 4: Zoom with Mouse

To better explore fractals, we have added a new functionality that allows the user to zoom-in, zoom-out.

- **Left mouse click:** zoom in around the clicked point.
	- Each click halves the width and height around the point by, esentially scaling the domain down by a factor of 2. Re-evaluates the expression in the new domain;
	- The user cannot zoom in beyond a 0.0001 x 0.0001 in domain size (e.g. very, very small window);
	- The maximum zoom level is: **1,638,400%**.
- **Right mouse click:** zoom out around the clicked point.
	- Each click doubles the width and height around the point, scaling the domain up by a factor of 2. Re-evaluates the expression in the new domain;
	- The user cannot zoom out past the original domain [-1,1]x[-1,1].
- **Reset Zoom button:** restores the domain back to the original domain [-1,1]x[-1,1], and re-evaluates the expression at the original domain.

At each zoom action, the evaluator uses the current expression in the expression Text Box and evaluates it over the new domain window. **If there is no expression in the text box, ParseException thrown!!!**

**Example at 1,638,400%** for a default `mandelbrot()`:

![MandelbrotZoomed](/images/mandelbrot1000_1638400zoom.jpg)


## Extension 5: Status Bar at the bottom of the window

At the bottom of the window, there is a status bar so that the user knows what they are looking at.

The status bar displays:
- Zoom: XXX%
- x = x.xxx
- y = y.yyy
- Domain: [xmin, xmax] x [ymin, ymax]
	
The **x** and **y** represent the current mouse position in the domain. It updates dynamically as you move the cursor inside the window.

This was implemented to help the user orient in the window:
- If the image looks weird and not as expected, look at the domain you are working in; it might be that you have zoomed in.
- You can always see exactly where you are.
- To go back to original domain, click `Reset Zoom` button. Refer back to Extension 4.

## Extension 6: AssignmentsLibrary Dropdown
Added a button allowing the user to select an assignment from the Assignment library.
The library is updated every time the user evaluates an assignment
    
## Running Picasso

To run Picasso, run `picasso.Main`

## Project Organization

`src` - the source code for the project

`conf` - the configuration files for the project

`images` - contains some sample images generated from Picasso. Some of the expressions for these images can be found in the `expressions` directory.

## Code Base History

This code base originated as a project in a course at Duke University.  The professors realized that the code could be designed better and refactored.  This code base has some code leftover from the original version.
