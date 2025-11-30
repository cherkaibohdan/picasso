package picasso.parser.language.expressions;

import picasso.parser.language.ExpressionTreeNode;

/**
 * Represents ImageClip in the Picasso language.
 * 
 * @author Rihards Paradnieks
 * 
 * 
 */
public class ImageClip extends ImageFunction {
	
	Clamp xClamped;
	Clamp yClamped;

	/**
	 * Create a imageClip expression tree that takes as parameters a string (file name) and two expressions
	 * 
	 * @param fileName - string, name of the file
	 * @param expr1 the first (left) expression to addition
	 * @param expr2 the second (right) expression to addition
	 */
	public ImageClip(String fileName, ExpressionTreeNode expr1, ExpressionTreeNode expr2) {
		super(fileName, expr1, expr2);
		
		this.xClamped = new Clamp(expr1);
		this.yClamped = new Clamp(expr2);
	}

	/**
	 * Evaluates this expression at the given x,y point by evaluating the imageClip of
	 * the function's parameters.
	 * 
	 * @return the color from evaluating the addition of the expressions parameters
	 */
	@Override
	public RGBColor evaluate(double x, double y) {
		RGBColor xColor = xClamped.evaluate(x, y);
		RGBColor yColor = yClamped.evaluate(x, y);
		
		// get the average of the channels and use that when calling image's evaluate 
		double xColorAvg = (xColor.getRed() + xColor.getGreen() + xColor.getBlue()) / 3.0;
		double yColorAvg = (yColor.getRed() + yColor.getGreen() + yColor.getBlue()) / 3.0;
		
		RGBColor imageClipColor = image.evaluate(xColorAvg, yColorAvg);
		return imageClipColor;
	}

}
