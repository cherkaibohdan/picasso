package picasso.parser.language.expressions;

import picasso.parser.language.ExpressionTreeNode;

/**
 * Represents ImageWrap in the Picasso language.
 * 
 * @author Rihards Paradnieks
 * @editor Simon Lopez-Trujillo
 * 
 * 
 */
public class ImageWrap extends ImageFunction {
	
	Wrap xWrap;
	Wrap yWrap;

	/**
	 * Create a imageWrap expression tree that takes as parameters a string (file name) and two expressions
	 * 
	 * @param fileName - string, name of the file
	 * @param expr1 the first (left) expression to addition
	 * @param expr2 the second (right) expression to addition
	 */
	public ImageWrap(String fileName, ExpressionTreeNode expr1, ExpressionTreeNode expr2) {
		super(fileName, expr1, expr2);
		
		this.xWrap = new Wrap(expr1);
		this.yWrap = new Wrap(expr2);
	}

	/**
	 * Evaluates this expression at the given x,y point by evaluating the imageWrap of
	 * the function's parameters.
	 * 
	 * @return the color from evaluating the addition of the expressions parameters
	 */
	@Override
	public RGBColor evaluate(double x, double y) {
		RGBColor xColor = xWrap.evaluate(x, y);
		RGBColor yColor = yWrap.evaluate(x, y);
		
		// get the average of the channels and use that when calling image's evaluate 
		double xColorAvg = (xColor.getRed() + xColor.getGreen() + xColor.getBlue()) / 3.0;
		double yColorAvg = (yColor.getRed() + yColor.getGreen() + yColor.getBlue()) / 3.0;
		
		RGBColor imageWrapColor = image.evaluate(xColorAvg, yColorAvg);
		return imageWrapColor;
	}

}
