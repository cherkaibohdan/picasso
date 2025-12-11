package picasso.parser.language.expressions;
import picasso.parser.language.ExpressionTreeNode;

/**
 * Represents the arc tangent function in the Picasso language.
 * 
 * @author Leon Hoang
 */
public class Atan extends UnaryFunction {

	/**
	 * Creates an arc tangent expression tree that takes as parameter the given expression
	 * @param param
	 */
	public Atan(ExpressionTreeNode param) {
		super(param);
	}

	/**
	 * Evaluates this expression at the given (x, y) point by evaluating the arc tangent of the function's parameter
	 * @param x: x value being passed in
	 * @param y: y value output
	 * @return the color from evaluating the arc tangent of the expression's parameter
	 */
	@Override
	public RGBColor evaluate(double x, double y) {
		RGBColor result = param.evaluate(x, y);
		double red = Math.atan(result.getRed()); //returns the arc tangent of red
		double green = Math.atan(result.getGreen()); //returns the arc tangent of green
		double blue = Math.atan(result.getBlue()); //returns the arc tangent of blue
		return new RGBColor(red, green, blue);
	}

}
