package picasso.parser.language.expressions;
import picasso.parser.language.ExpressionTreeNode;

/**
 * Create a cos unary function using the picasso libarary
 * 
 * @author Philip Kwan
 */
public class Cos extends UnaryFunction {
	/**
	 * Create a cosine expression tree that takes as a parameter the given expression
	 * @param param the expression to Cos 
	 */
    public Cos(ExpressionTreeNode param) { //same as floor.java but for Cos
        super(param);
    }
    /**
     * Evaluates this expression at the given x,y point by evaluating the cosine  of
	 * the function's parameter.
     * @param x: x value of the point we're running cosine on. 
     * @param y: y value of the point being cosine'd 
	 * @return the color from evaluating the cosine of the expression's parameter
     */
    @Override //change floor to cos
    public RGBColor evaluate(double x, double y) {
        RGBColor result = param.evaluate(x, y);
        double red = Math.cos(result.getRed()); //return the cosine of red 
        double green = Math.cos(result.getGreen());//return the cosine of green 
        double blue = Math.cos(result.getBlue());//return the cosine of blue 
        return new RGBColor(red, green, blue);   
        }
}
