package picasso.parser.language.expressions;
import picasso.parser.language.ExpressionTreeNode;

/**
 * Represents the sine unary function in the Picasso Language. 
 * 
 * @author Leon Hoang
 */
public class Sin extends UnaryFunction {

	/**
	 * Create a sine expression tree 
	 * @param param the expression to Sin
	 */
	public Sin(ExpressionTreeNode param) {
		super(param);
	}

	/**
	 * Evaluate this expression at the given x,y point by evaluating the sine of 
	 * the function's parameter.
	 * @param x x value of the point we call sin on
	 * @param y y value of the point we call sin on
	 * @return the color from evaluating the sine of the expression's x and y
	 * 
	 */
	@Override
	public RGBColor evaluate(double x, double y) {
		
		RGBColor result = param.evaluate(x, y);
        double red = Math.sin(result.getRed()); //return the sine of red 
        double green = Math.sin(result.getGreen()); //return the sine of green 
        double blue = Math.sin(result.getBlue()); //return the sine of blue 
        return new RGBColor(red, green, blue);
        
	}

}
