package picasso.parser.language.expressions;

import picasso.parser.language.ExpressionTreeNode;

/**
 * Represents addition in the Picasso language.
 * 
 * @author Rihards Paradnieks
 * 
 * 
 */
public class Addition extends BinaryOperator {

	/**
	 * Create an addition expression tree that takes as parameters two expressions
	 * 
	 * @param expr1 the first (left) expression to addition
	 * @param expr2 the second (right) expression to addition
	 */
	public Addition(ExpressionTreeNode expr1, ExpressionTreeNode expr2) {
		super(expr1, expr2);
	}

	/**
	 * Evaluates this expression at the given x,y point by evaluating the addition of
	 * the function's parameters.
	 * 
	 * As a reference used ReferenceForExpressionEvaluations, but updated logic
	 * 
	 * @return the color from evaluating the addition of the expressions parameters
	 */
	@Override
	public RGBColor evaluate(double x, double y) {
		RGBColor left = expr1.evaluate(x, y);
		RGBColor right = expr2.evaluate(x, y);
		
		double red = left.getRed() + right.getRed();
		double green = left.getGreen() + right.getGreen();
		double blue = left.getBlue() + right.getBlue();
		return new RGBColor(red, green, blue);
	}

}
