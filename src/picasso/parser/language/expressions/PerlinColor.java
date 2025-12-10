package picasso.parser.language.expressions;

import picasso.model.ImprovedNoise;
import picasso.parser.language.ExpressionTreeNode;

/**
 * Represents PerlinColor in the Picasso language.
 * 
 * @author Rihards Paradnieks
 * 
 * 
 */
public class PerlinColor extends PerlinFunction {
	
	
	/**
	 * Create a perlinColor expression tree that takes two expressions as params
	 * 
	 * @param expr1 the first (left) expression
	 * @param expr2 the second (right) expression
	 */
	public PerlinColor(ExpressionTreeNode expr1, ExpressionTreeNode expr2) {
		super(expr1, expr2);
	}

	/**
	 * Evaluates this expression at the given x,y point by evaluating the PerlinColor of
	 * the function's parameters.
	 * 
	 * @return the color from evaluating perlinColor
	 */
	@Override
	public RGBColor evaluate(double x, double y) {
		RGBColor left = expr1.evaluate(x, y);
		RGBColor right = expr2.evaluate(x, y);
		
		double red = ImprovedNoise.noise(left.getRed() + 0.3, right.getRed() + 0.3, 0);
		double blue = ImprovedNoise.noise(left.getBlue() + 0.1, right.getBlue() + 0.1, 0);
		double green = ImprovedNoise.noise(left.getGreen() - 0.8, right.getGreen() - 0.8, 0);
		return new RGBColor(red, green, blue);
	}

}
