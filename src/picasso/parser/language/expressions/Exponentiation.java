package picasso.parser.language.expressions;
import picasso.parser.language.ExpressionTreeNode;

/**
 * Represents exponentiation using ^ from the Picasso Library: left ^ right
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
		//old
		//double red = Math.pow(left.getRed(), right.getRed()); //returns the power of red in the order x^y or left ^right
		//double green = Math.pow(left.getGreen(), right.getGreen());  //returns the power of green
		//double blue = Math.pow(left.getBlue(), right.getBlue());  //returns the power of blue
		//return new RGBColor(red, green, blue);
		
		//new
		//error handling using try and except //we aren't fixing invalid results yet, just flagging infinity or NaN valuee.
		double red, green, blue;
	    try {
	    	//attempting exponentiation  // Math.pow() can produce NaN or Infinity in some cases
	        red= Math.pow(left.getRed(),right.getRed());
	        green =Math.pow(left.getGreen(),right.getGreen());
	        blue= Math.pow(left.getBlue(),right.getBlue());
	    }
	    
	    catch (Exception e) {  //catching 
	        System.err.println("failed exponentiation at ("+x+", "+y+")");
	        return new RGBColor(0,0,0); //fallback rather than crash
	    }
	    //these tell us where exponentiation breaks down mathematically being (NaN or infinity)
	    if (Double.isNaN(red) || Double.isInfinite(red)) {
	        System.err.println("red channel invalid at ("+x+","+y+")");
	    }
	    if (Double.isNaN(green) || Double.isInfinite(green)) {
	        System.err.println("green channel invalid at ("+x+","+y+")");
	    }
	    if (Double.isNaN(blue) || Double.isInfinite(blue)) {
	        System.err.println("blue channel invalid at("+x+","+y+")");
	    }
	    return new RGBColor(red, green, blue);
	}
	
}
