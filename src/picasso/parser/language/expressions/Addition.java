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
	 * Create an absolute value expression tree that takes as a parameter the given expression
	 * 
	 * @param param the expression to abs
	 */
	public Addition(ExpressionTreeNode param1, ExpressionTreeNode param2) {
		super(param1, param2);
	}

	/**
	 * Evaluates this expression at the given x,y point by evaluating the addition of
	 * the function's parameters.
	 * 
	 * As a reference used ReferenceForExpressionEvaluations, but updated logic
	 * 
	 * @return the color from evaluating the addition of the expression's parameters
	 */
	@Override
	public RGBColor evaluate(double x, double y) {
		RGBColor left = param1.evaluate(x, y);
		RGBColor right = param2.evaluate(x, y);
		
		double red = left.getRed() + right.getRed();
		double green = left.getGreen() + right.getGreen();
		double blue = left.getBlue() + right.getBlue();
		return new RGBColor(red, green, blue);
	}

}
