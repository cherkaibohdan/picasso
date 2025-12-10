package picasso.parser.language.expressions;

import picasso.parser.language.ExpressionTreeNode;

/**
 * Represents Division in the Picasso language. Went off of multiplication code
 * 
 * @author Bohdan Cherkai
 * 
 */
public class Division extends BinaryOperator {

	/**
	 * Create a division expression tree that takes as parameters two expressions
	 * 
	 * @param expr1 the first (left) expression to divide
	 * @param expr2 the second (right) expression to be divided by
	 */
	
	public Division(ExpressionTreeNode expr1, ExpressionTreeNode expr2) {
		super(expr1, expr2);
	}

	/**
	 * Evaluates this expression at the given x,y point by evaluating the division of
	 * the function's expressions.
	 * 
	 * As a reference used ReferenceForExpressionEvaluations, but updated logic
	 * 
	 * @return the color from evaluating the division of the expression's parameters
	 */
	@Override
	public RGBColor evaluate(double x, double y) {
		
		RGBColor left = expr1.evaluate(x, y);
		RGBColor right = expr2.evaluate(x, y);
				
		if (right.getRed() == 0 || right.getGreen() == 0 || right.getBlue() == 0) {
			throw new ArithmeticException("cannot divide by zero");
		}
		
		double red = left.getRed() / right.getRed(); 		
		double green = left.getGreen() / right.getGreen();
		double blue = left.getBlue() / right.getBlue();
		return new RGBColor(red, green, blue);
	}
}