package picasso.parser.language.expressions;

import picasso.parser.language.ExpressionTreeNode;

/**
 * Represents Multiplication in the Picasso language. Went off of rihard's code 
 * 
 * @author Philip Kwan
 * 
 */
public class Multiplication extends BinaryOperator {

	/**
	 * Create a multiplication expression tree that takes as parameters two expressions
	 * 
	 * @param expr1 the first (left) expression to multiply
	 * @param expr2 the second (right) expression to multiply
	 */
	
	public Multiplication(ExpressionTreeNode expr1, ExpressionTreeNode expr2) {
		super(expr1, expr2);
	}

	/**
	 * Evaluates this expression at the given x,y point by evaluating the multiplcation of
	 * the function's expressions.
	 * 
	 * As a reference used ReferenceForExpressionEvaluations, but updated logic
	 * 
	 * @return the color from evaluating the multiplication of the expression's parameters
	 */
	@Override
	public RGBColor evaluate(double x, double y) {
		RGBColor left = expr1.evaluate(x, y);
		RGBColor right = expr2.evaluate(x, y);
		
		double red = left.getRed() * right.getRed(); 
		double green = left.getGreen() * right.getGreen();
		double blue = left.getBlue() * right.getBlue();
		return new RGBColor(red, green, blue);
	}
}