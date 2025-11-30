package picasso.parser.language.expressions;

import picasso.parser.language.ExpressionTreeNode;

/**
 * Represents the Wrap function in the Picasso language.
 * 
 * @author Robert C. Duvall
 * @author Sara Sprenkle
 * @author Simon Lopez-Trujillo
 * 
 */
public class Wrap extends UnaryFunction {

	/**
	 * Create a Wrap expression tree that takes as a parameter the given expression
	 * 
	 * @param param the expression to wrap
	 */
	public Wrap(ExpressionTreeNode param) {
		super(param);
	}

	/**
	 * Evaluates this expression at the given x,y point by evaluating the max and min number of
	 * the function's parameter.
	 * 
	 * @return the color from evaluating the wrap of the expression's parameter
	 */
	@Override
	public RGBColor evaluate(double x, double y) {
		RGBColor result = param.evaluate(x, y);
		double red = result.getRed();
		double green = result.getGreen();
		double blue = result.getBlue();
		if (result.getRed() > 1) {
			double wrapCount = (result.getRed() - 1)%3;
			red = -1 + wrapCount;
		}
		else if (result.getRed() < -1) {
			double wrapCount = (result.getRed() + 1)%3;
			red = 1 + wrapCount;
		}
		if (result.getGreen() > 1) {
			double wrapCount = (result.getGreen() - 1)%3;
			green = -1 + wrapCount;
		}
		else if (result.getGreen() < -1) {
			double wrapCount = (result.getGreen() + 1)%3;
			green = 1 + wrapCount;
		}
		if (result.getBlue() > 1) {
			double wrapCount = (result.getBlue() - 1)%3;
			blue = -1 + wrapCount;
		}
		else if (result.getBlue() < -1) {
			double wrapCount = (result.getBlue() + 1)%3;
			blue = 1 + wrapCount;
		}
		
		
		return new RGBColor(red, green, blue);
	}

}
