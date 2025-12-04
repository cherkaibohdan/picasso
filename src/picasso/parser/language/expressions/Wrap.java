package picasso.parser.language.expressions;

import picasso.parser.language.ExpressionTreeNode;

/**
 * Represents the Wrap function in the Picasso language.
 * 
 * @author Simon Lopez-Trujillo
 * @author Rihards Paradnieks
 * 
 */
public class Wrap extends UnaryFunction {

	/**
	 * Create a Wrap expression tree that takes as a parameter the given expression
	 * 
	 * @param param the expression to wrap
	 */
	public Wrap(ExpressionTreeNode param) {
		super(param);
	}

	/**
	 * Evaluates this expression at the given x,y point by wrapping
	 * each color component of expression around [-1, 1] (e.g., 1.5 -> -0.5)
	 * 
	 * Mental model of the wrap function: Consider someone, say, a hiker, starting at 0.
	 * If they move PAST the boundary, then you shift them by the range of the boundary.
	 * Since our interval is [-1,1], then the range is clearly 2.
	 * BUT, you only shift the walker if it moves PAST the boundary, e.g. if the walker gets 
	 * to 1, then you do not shift it to -1 unless he moves past 1. WLOG, similar argument holds
	 * in the other direction.
	 * 
	 * If someone moves past 1, say x>1, then you shift them back by the range -> x=x-2 until x is within the interval.
	 * 
	 * If someone moves past -1, i.e. x<-1, then you shift them forward by the range -> x=x+2 until x is within the interval.
	 * 
	 * This describes the logic of our wrap function.
	 * 
	 * E.g. if 5->1, -5->-1, 1->1, -1->1, -1.5->0.5, 2.3->0.3, etc.
	 * 
	 * @return the color from evaluating the wrap of the expression's parameter
	 */
	
	private double wrapComponent(double component) {
		
		while (component > 1) {
			component -= 2;
		}
		
		while (component < -1) {
			component += 2;
		}
		
		return component;
	}
	
	@Override
	public RGBColor evaluate(double x, double y) {
		RGBColor result = param.evaluate(x, y);
		
		double red = wrapComponent(result.getRed());
		double green = wrapComponent(result.getGreen());
		double blue = wrapComponent(result.getBlue());		
		
		return new RGBColor(red, green, blue);
	}

}
