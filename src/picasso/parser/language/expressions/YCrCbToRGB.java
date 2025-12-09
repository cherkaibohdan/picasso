package picasso.parser.language.expressions;
import picasso.parser.language.ExpressionTreeNode;

/**
 * Create a unary function converting YCrCb to RGB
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
		double Y = result.getRed();
		double Cb = result.getGreen();
		double Cr = result.getBlue();
		
		double red = Y + 1.402 * Cr;
		double green = Y - 0.344136 * Cb - 0.714136 * Cr;
		double blue = Y + 1.772 * Cb;
		
		return new RGBColor(red, green, blue);
	}

}
