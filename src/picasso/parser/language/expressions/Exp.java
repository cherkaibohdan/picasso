package picasso.parser.language.expressions;
import picasso.parser.language.ExpressionTreeNode;

/**
 * Represents the exponential function in the Picasso language.
 * 
 * @author Leon Hoang
 */
public class Exp extends UnaryFunction {

	/**
	 * Creates an exp expression tree that takes as a parameter the given expression
	 * @param param
	 */
	public Exp(ExpressionTreeNode param) {
		super(param);
	}

	/**
	 * Evaluates this expression at the given (x, y) point by evaluating the exponential of the function's parameter
	 * @param x: x value being passed in
	 * @param y: y value output
	 * @return the color from evaluating the exponential of the expression's parameter
	 */
	@Override
	public RGBColor evaluate(double x, double y) {
		RGBColor result = param.evaluate(x, y);
		double red = Math.exp(result.getRed()); //returns the exponential of red
		double green = Math.exp(result.getGreen()); //returns the exponential of green
		double blue = Math.exp(result.getBlue()); //returns the exponential of blue
		return new RGBColor(red, green, blue);
	}
	
}
