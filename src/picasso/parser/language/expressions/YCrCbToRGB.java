package picasso.parser.language.expressions;
import picasso.parser.language.ExpressionTreeNode;

/**
 * Represents the yCrCbToRGB function in the Picasso language.
 * 
 * @author Leon Hoang
 */
public class YCrCbToRGB extends UnaryFunction {

   /**
	* Creates a YCrCbToRGB expression tree that takes as a parameter the given expression
	* @param param the given expression
	*/
	public YCrCbToRGB(ExpressionTreeNode param) {
		super(param);
	}

	/**
	 * Evaluates this expression at the given (x, y) point by evaluating the
	 * YCrCbToRGB of the function's parameter
	 * 
	 * @param x: x value being passed in
	 * @param y: y value output
	 * @return the color from evaluating the YCrCb to RGB of the expression's
	 */
	@Override
	public RGBColor evaluate(double x, double y) {
		RGBColor result = param.evaluate(x, y);
		double red = result.getRed() + result.getBlue() * 1.4022;
		double green = result.getRed() + result.getGreen() * -0.3456 + result.getBlue() * -0.7145;
		double blue = result.getRed() + result.getGreen() * 1.7710;
		return new RGBColor(red, green, blue);
	}

}
