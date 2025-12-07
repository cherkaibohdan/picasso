package picasso.parser.language.expressions;
import picasso.parser.language.ExpressionTreeNode;

/**
 * Represents exponentiation using ^ from the Picasso Library: left ^ right
 * If exponentiation produces any component either NaN or Inf, we return the component as 0.0
 * 
 * @author Philip Kwan
 */
public class Exponentiation extends BinaryOperator { //had to change to binary operator

	/**
	 * Creates an exponentiation expression tree that takes parameters for left (expr1) and right (expr2) as the given expression
	 * @param expr1 (left), expr2 (right)
	 */
	public Exponentiation(ExpressionTreeNode expr1, ExpressionTreeNode expr2) {
		super(expr1, expr2);  //inherited from the binary operator
	}

	/**
	 * Evaluates this expression at the given (x, y) point by evaluating x to the power of y 
	 * @param x: x value being passed in
	 * @param y: y value being passed in
	 * @return the color from evaluating x^y
	 */
	@Override
	public RGBColor evaluate(double x, double y) {
		RGBColor left  = expr1.evaluate(x, y);
		RGBColor right = expr2.evaluate(x,y);
	
		double red = Math.pow(left.getRed(),right.getRed());
	    double green = Math.pow(left.getGreen(),right.getGreen());
	    double blue = Math.pow(left.getBlue(),right.getBlue());

		red = catchNaNOrInf(red);
		green = catchNaNOrInf(green);
		blue = catchNaNOrInf(blue);
		
		return new RGBColor(red, green, blue);
	}

	private double catchNaNOrInf(double component) {
		if (Double.isNaN(component) || Double.isInfinite(component)) {
			component = 0.0;
		}
		return component;
	}
}
