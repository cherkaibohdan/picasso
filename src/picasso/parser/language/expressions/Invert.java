package picasso.parser.language.expressions;
import picasso.parser.language.ExpressionTreeNode;

/**
 * Represents the invert unary operator in the Picasso language.
 * 
 * @author Rihards Paradnieks
 */
public class Invert extends UnaryFunction {

	/**
	 * Create an invert expression tree 
	 * @param param the expression to Sin
	 */
	public Invert(ExpressionTreeNode param) {
		super(param);
	}

	/**
	 * Evaluate this expression at the given x,y point by first evaluating the function's parameter,
	 * and then negating each color component.
	 * @param x x value of the point we call sin on
	 * @param y y value of the point we call sin on
	 * @return the color from evaluating whose red, green, and blue components are negated.
	 * 
	 */
	@Override
	public RGBColor evaluate(double x, double y) {
		
		RGBColor result = param.evaluate(x, y);
        double red = -result.getRed();
        double green = -result.getGreen();
        double blue = -result.getBlue(); 
        return new RGBColor(red, green, blue);
        
	}

}
