package picasso.parser.language.expressions;
import picasso.parser.language.ExpressionTreeNode;

/**
 * Create a unary function converting RGB to YCrCb
 * 
 * @author Leon Hoang
 */
public class RgbToYCrCb extends UnaryFunction {

	/**
	 * Creates a RgbToYCrCb expression tree that takes as a parameter the given expression
	 * @param param the given expression
	 */
	public RgbToYCrCb(ExpressionTreeNode param) {
		super(param);
	}

	/**
	 * Evaluates this expression at the given (x, y) point by evaluating the rgbToYCrCb of the function's parameter
	 * @param x: x value being passed in
	 * @param y: y value output
	 * @return the color from evaluating the RGB to YCrCb of the expression's parameter's absolute value
	 */
	@Override
	public RGBColor evaluate(double x, double y) {
		RGBColor result = param.evaluate(x, y);
		double red = result.getRed();
		double green = result.getGreen();
		double blue = result.getBlue();
		
		double Y = 0.299 * red + 0.587 * green + 0.114 * blue;
		double Cr = (red - Y) / 1.402;
		double Cb = (blue - Y) / 1.772;
		
		return new RGBColor(Y, Cb, Cr);
	}

}
