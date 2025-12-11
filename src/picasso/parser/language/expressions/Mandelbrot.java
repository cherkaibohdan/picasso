package picasso.parser.language.expressions;

import picasso.parser.language.ExpressionTreeNode;

/**
 * Represents the Mandelbrot fractal as a Picasso expression.
 * 
 * Can be called using: mandelbrot() <- uses default 1000 iterations or
 * mandelbrot(int iterations) <- if double is passed in, it gets rounded and the rounded integer used for iterations.
 * 
 * @author Rihards Paradnieks
 */
public class Mandelbrot extends ExpressionTreeNode {
	
	private static final int DEFAULT_MAX_ITER = 1000;
	private static final double RADIUS = 2.0;
	
	private static final double X_MIN = -2.0;
	private static final double X_MAX = 0.47;
	private static final double Y_MIN = -1.12;
	private static final double Y_MAX = 1.12;
	
	private final int iter;
	
	
	public Mandelbrot() {
		this(DEFAULT_MAX_ITER);
	}
	
	public Mandelbrot(int iter) {
		this.iter = iter;
	}
	
	
	/** 
	 * Evaluate method - The implementation follows closely implementing wikipedia's pseudocode
	 * found here: https://en.wikipedia.org/wiki/Mandelbrot_set, Computer drawings sections
	 * 
	 * for each pixel (Px, Py) on the screen do
	 *   x0 := scaled x coordinate of pixel (scaled to lie in the Mandelbrot X scale (-2.00, 0.47))
	 *   y0 := scaled y coordinate of pixel (scaled to lie in the Mandelbrot Y scale (-1.12, 1.12))
	 *   x := 0.0
	 *   y := 0.0
	 *   iteration := 0
	 *   max_iteration := 1000
	 *   while (x^2 + y^2 ≤ 2^2 AND iteration < max_iteration) do
	 *       xtemp := x^2 - y^2 + x0
	 *       y := 2*x*y + y0
	 *       x := xtemp
	 *       iteration := iteration + 1
	 *
	 *   color := palette[iteration]
	 *   plot(Px, Py, color)
	 */
	@Override
	public RGBColor evaluate(double x, double y) {
		
		double x0 = Image.mapToScale(Image.normalized(x), X_MIN, X_MAX);
		double y0 = Image.mapToScale(Image.normalized(y), Y_MIN, Y_MAX);
		
		double xi = 0;
		double yi = 0;
		
		int iteration = 0;
		int maxIteration = this.iter;
		
		while((xi*xi) + (yi*yi) <= (RADIUS*RADIUS) && iteration < maxIteration) {
			double xtemp = xi*xi-yi*yi+x0;
			yi = 2*xi*yi + y0;
			xi = xtemp;
			iteration++;
		}
		
		double t = (double)iteration / maxIteration;
		
		if (t == 1) {
			return new RGBColor(-1,-1,-1);
		}
		
		double red = Math.cos(0.5*Math.PI*t);
		double green = Math.sin(10*Math.PI*t);
		double blue = Math.cos(6*Math.PI*t);
		
		return new RGBColor(red, green, blue);
	}
	
	@Override
	public boolean equals(Object o) {
		if (o == this) {
			return true;
		}
		
		// instance of Mandelbrot
		if (!(o instanceof Mandelbrot)) {
			return false;
		}


		Mandelbrot bo = (Mandelbrot) o;

		// check if all parameters are equal
		if (this.iter != bo.iter) {
			return false;
		}
		
		return true;
	}
	
	@Override
	public String toString() {
		String classname = this.getClass().getName();
		return classname.substring(classname.lastIndexOf(".") + 1) + "(" + this.iter + ")";
	}
}