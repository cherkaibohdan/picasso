package picasso.parser.language.expressions;
import picasso.parser.language.ExpressionTreeNode;

/**
 * Represents the log unary function in the Picasso language.
 * 
 * @author Leon Hoang
 */
public class Log extends UnaryFunction {

	/**
	 * Creates a log expression tree that takes as a parameter the given expression
	 * @param param given expression
	 */
	public Log(ExpressionTreeNode param) {
		super(param);
	}

	/**
	 * Evaluates this expression at the given (x, y) point by evaluating the log of the function's parameter
	 * @param x: x value being passed in
	 * @param y: y value output
	 * @return the color from evaluating the log of the expression's parameter's absolute value
	 */
	@Override
	public RGBColor evaluate(double x, double y) {
		RGBColor result = param.evaluate(x, y);
		double red = Math.log(Math.abs(result.getRed())); //returns the log of red
		double green = Math.log(Math.abs(result.getGreen())); //returns the log of green
		double blue = Math.log(Math.abs(result.getBlue())); //returns the log of blue
		return new RGBColor(red, green, blue);
	}

}
