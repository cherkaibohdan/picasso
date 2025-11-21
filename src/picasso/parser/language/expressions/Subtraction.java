package picasso.parser.language.expressions;

import picasso.parser.language.ExpressionTreeNode;

/**
 * Represents addition in the Picasso language. Went off of rihard's code 
 * 
 * @author Philip Kwan
 * @author Rihards Paradnieks
 * 
 */
public class Subtraction extends BinaryOperator {

	/**
	 * Create a subtraction expression tree that takes as parameters two expressions
	 * 
	 * @param param1 the first (left) expression to subtraction
	 * @param param2 the second (left) expression to subtraction
	 */
	
	public Subtraction(ExpressionTreeNode param1, ExpressionTreeNode param2) {
		super(param1, param2);
	}

	/**
	 * Evaluates this expression at the given x,y point by evaluating the Subtraction of
	 * the function's parameters.
	 * 
	 * As a reference used ReferenceForExpressionEvaluations, but updated logic
	 * 
	 * @return the color from evaluating the Subtraction of the expression's parameters
	 */
	@Override
	public RGBColor evaluate(double x, double y) {
		RGBColor left = param1.evaluate(x, y);
		RGBColor right = param2.evaluate(x, y);
		
		double red = left.getRed() - right.getRed(); 
		double green = left.getGreen() - right.getGreen();
		double blue = left.getBlue() - right.getBlue();
		return new RGBColor(red, green, blue);
	}

}
