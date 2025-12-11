package picasso.parser.language.expressions;

import picasso.parser.language.ExpressionTreeNode;

/**
 * Represents modulo operation in the Picasso language.
 * 
 * @author Leon Hoang
 */
public class Modulo extends BinaryOperator {

	/**
	 * Creates a modulo expression tree that takes parameters for left(expr1)
	 * and right (expr2) as the given expression
	 * @param expr1 (left), expr2 (right)
	 */
	public Modulo(ExpressionTreeNode expr1, ExpressionTreeNode expr2) {
		super(expr1, expr2);
	}

	/**
	 * Evaluates this expression at the given (x, y) point by evaluating x mod y
	 * 
	 * @param x x value being passed in
	 * @param y y value being passed in
	 * @return the color from evaluating x%y
	 */
	@Override
	public RGBColor evaluate(double x, double y) {
		RGBColor left  = expr1.evaluate(x, y);
		RGBColor right = expr2.evaluate(x,y);
		
		double red = catchNaNOrInf(left.getRed() % right.getRed()); 
		double green = catchNaNOrInf(left.getGreen() % right.getGreen());  
		double blue = catchNaNOrInf(left.getBlue() % right.getBlue()); 
		return new RGBColor(red, green, blue);
	}

}
