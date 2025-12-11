package picasso.parser.language.expressions;
import picasso.parser.language.ExpressionTreeNode;

/**
 * Represents the tangent unary function in the Picasso language.
 * 
 * @author Bohdan Cherkai
 */

public class Tan extends UnaryFunction {
	/**
	 * Creates a tangent expression tree that takes as a parameter the given expression
	 */
	public Tan(ExpressionTreeNode param) { //same as floor.java but for Tan
		super(param);
	}
	/**
	 * Evaluates this expression at the given (x, y) point by evaluating the tangent of the function's parameter
	 * @param x: x value being passed in
	 * @param y: y value output
	 * @return the color from evaluating the tangent of the expression's parameter
	 */
	@Override
	public RGBColor evaluate(double x, double y) {
		RGBColor result = param.evaluate(x, y);
		double red = Math.tan(result.getRed()); //returns the tangent of red
		double green = Math.tan(result.getGreen()); //returns the tangent of green
		double blue = Math.tan(result.getBlue()); //returns the tangent of blue
		return new RGBColor(red, green, blue);
	}

}
