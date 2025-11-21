package picasso.parser.language.expressions;

import picasso.parser.language.ExpressionTreeNode;

/**
 * Represents the Clamp function in the Picasso language.
 * 
 * @author Robert C. Duvall
 * @author Sara Sprenkle
 * @author Simon Lopez-Trujillo
 * 
 */
public class Clamp extends UnaryFunction {

	/**
	 * Create a Clamp expression tree that takes as a parameter the given expression
	 * 
	 * @param param the expression to clamp
	 */
	public Clamp(ExpressionTreeNode param) {
		super(param);
	}

	/**
	 * Evaluates this expression at the given x,y point by evaluating the max and min number of
	 * the function's parameter.
	 * 
	 * @return the color from evaluating the clamp of the expression's parameter
	 */
	@Override
	public RGBColor evaluate(double x, double y) {
		RGBColor result = param.evaluate(x, y);
		double red = Math.max(-1, Math.min(result.getRed(), 1));
		double green = Math.max(-1, Math.min(result.getGreen(), 1));
		double blue = Math.max(-1, Math.min(result.getBlue(), 1));
		return new RGBColor(red, green, blue);
	}

}
