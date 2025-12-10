package picasso.parser.language.expressions;

import picasso.model.ImprovedNoise;
import picasso.parser.language.ExpressionTreeNode;

/**
 * Represents PerlinBW in the Picasso language.
 * 
 * @author Rihards Paradnieks
 * 
 * 
 */
public class PerlinBW extends PerlinFunction {
	
	
	/**
	 * Create a perlinBW expression tree that takes two expressions as params
	 * 
	 * @param expr1 the first (left) expression
	 * @param expr2 the second (right) expression
	 */
	public PerlinBW(ExpressionTreeNode expr1, ExpressionTreeNode expr2) {
		super(expr1, expr2);
	}

	/**
	 * Evaluates this expression at the given x,y point by evaluating the PerlinBW of
	 * the function's parameters.
	 * 
	 * @return the color from evaluating perlinBW
	 */
	@Override
	public RGBColor evaluate(double x, double y) {
		RGBColor left = expr1.evaluate(x, y);
		RGBColor right = expr2.evaluate(x, y);
		
		double grey = ImprovedNoise.noise(left.getRed() + right.getRed(), left.getGreen() + right.getGreen(),
				left.getBlue() + right.getBlue());
		return new RGBColor(grey, grey, grey);
	}

}
