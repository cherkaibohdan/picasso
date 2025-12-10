package picasso.view.commands;

import java.awt.Color;
import java.awt.Dimension;

import javax.swing.JOptionPane;
import javax.swing.JTextField;

import picasso.model.Pixmap;
import picasso.parser.ExpressionTreeGenerator;
import picasso.parser.ParseException;
import picasso.parser.language.ExpressionTreeNode;
import picasso.util.Command;

/**
 * Evaluate an expression for each pixel in a image.
 * 
 * @author Robert C Duvall
 * @author Sara Sprenkle
 * @author Leon Hoang
 * @author Simon Lopez-Trujillo
 * @author Philip Kwan
 * @author Rihards Paradnieks
 */
public class Evaluator implements Command<Pixmap> {
	public static final double DOMAIN_MIN = -1;
	public static final double DOMAIN_MAX = 1;
	
	private double domainMinX = DOMAIN_MIN, domainMinY = DOMAIN_MIN;
	private double domainMaxX = DOMAIN_MAX, domainMaxY = DOMAIN_MAX;
	
	private static final double MAX_ZOOM = DOMAIN_MAX - DOMAIN_MIN;
	private static final double MIN_ZOOM = 0.0001;
	
	// Instance variable
	private String expression;
	private JTextField expressionInput;
	
	/**
	 * Constructor that takes a String as parameter
	 * @param expression input expression
	 */
	public Evaluator(String expression) {
		this.expression = expression;
	}
	
	/**
	 * Constructor that takes a JTextField as parameter
	 * @param expression input expression
	 */
	public Evaluator(JTextField expressionInput) {
		this.expressionInput = expressionInput;
	}
	
	/**
	 * Sets a new expression for the evaluator (support file Reader)
	 * @param expression the new expression string
	 */
	public void setExpression(String expression) {
		this.expression = expression;
		// Clear expressionInput if using JTextField constructor
		this.expressionInput = null;
	}

	/**
	 * Evaluate an expression for each point in the image.
	 */
	public void execute(Pixmap target) {
		try {
			// create the expression to evaluate just once
			ExpressionTreeNode expr = createExpression();
			
			if (expr == null) {
				throw new ParseException("Expression is null; nothing to evaluate.");
			}
			// evaluate it for each pixel
			Dimension size = target.getSize();
			for (int imageY = 0; imageY < size.height; imageY++) {
				double evalY = imageToDomainY(imageY, size.height);
				for (int imageX = 0; imageX < size.width; imageX++) {
					double evalX = imageToDomainX(imageX, size.width);
					Color pixelColor = expr.evaluate(evalX, evalY).toJavaColor();
					target.setColor(imageX, imageY, pixelColor);
				}
			}
		} catch (ParseException e) {
			JOptionPane.showMessageDialog(null, 
					e.getMessage(),
					"Error",
					JOptionPane.ERROR_MESSAGE);
		} catch (RuntimeException e) {
			e.printStackTrace();
			JOptionPane.showMessageDialog(null, 
					"Unexpected error during evaluation: " + e.getMessage(),
					"Error",
					JOptionPane.ERROR_MESSAGE);
		}
	}

	/** 
	 * Phil 12/7 
	 * Everything above's the same.  ^
	 * my new extension for "generate expressions based on a string"
	 * The program first checks whether the input is a known keyword.
	 * If it is, the system swaps the keyword with the associated expression before parsing.
	 */
	private ExpressionTreeNode createExpression() { //made my edits to this function 
	    ExpressionTreeGenerator expTreeGen = new ExpressionTreeGenerator();
	    //we first read teh text from GUI input if provided
	    if (expressionInput !=null) { //can't be null 
	        expression= expressionInput.getText();
	    }
	  
	    //available options are "rings", "checkers", and "waves" 
	    String preset=picasso.view.ExpressionLibrary.lookup(expression);//find epression in the ExpressionLibrary I just made. is it a preset keyword?
	    if (preset!= null) { 
	    	System.out.println("Preset detected:"+ expression +" "+ preset);  //replace keyword with actual expression
	        expression = preset;
	    }
	    // ---------------------------------------------------------
	    // System.out.println(expression);
	    return expTreeGen.makeExpression(expression); //returns the resulting expression
	}
	
	 /**
     * Convert from image x coordinate to domain x coordinate.
     */
    public double imageToDomainX(int x, int width) {
        double range = domainMaxX - domainMinX;
        return ((double) x / (width)) * range + domainMinX;
    }

    /**
     * Convert from image y coordinate to domain y coordinate.
     */
    public double imageToDomainY(int y, int height) {
        double range = domainMaxY - domainMinY;
        return ((double) y / (height)) * range + domainMinY;
    }
	
	
	/**
	 * Resets domain back to the original [-1,1]x[-1,1].
	 * 
	 */
	public void resetDomain() {
		domainMinX = DOMAIN_MIN;
		domainMinY = DOMAIN_MIN;
		domainMaxX = DOMAIN_MAX;
		domainMaxY = DOMAIN_MAX;
	}
	
	/**
	 * Zoom the domain around the pixel by a zoom factor.
	 * zoomFactor < 1 -> zooming in
	 * zoomFactor > 1 -> zooming out
	 * 
	 * Post-conditions:
	 * 1) Never zoom out past the original domain [-1,1]x[-1,1]
	 * 2) Never zoom in past a domain smaller than the minimum zoom, e.g., |0.0001|x|0.0001|
	 * 
	 * @param pixelX - x coordinate in domain
	 * @param pixelY - y coordinate in domain
	 * @param size - image size
	 * @param zoomFactor - by how much to zoom
	 * 
	 */
	public void zoomAt(int pixelX, int pixelY, Dimension size, double zoomFactor) {
		double centerX = imageToDomainX(pixelX, size.width);
		double centerY = imageToDomainY(pixelY, size.height);
		
		double width = domainMaxX - domainMinX;
		double height = domainMaxY - domainMinY;
		
		double newWidth = width * zoomFactor;
		double newHeight = height * zoomFactor;
		
		// Enforcing post-condition 1)
		if (newWidth > MAX_ZOOM || newHeight > MAX_ZOOM) {
			resetDomain();
			return;
		}
		
		// Enforcing post-condition 2)
		if (newWidth < MIN_ZOOM || newHeight < MIN_ZOOM) {
			return;
		}
		
		double minX = centerX-newWidth / 2.0;
		double maxX = centerX+newWidth / 2.0;
		double minY = centerY-newHeight / 2.0;
		double maxY = centerY+newHeight / 2.0;
		
		// shifting back so that we stay in [-1,1]x[-1,1] domain
		if (minX < DOMAIN_MIN) {
			double shift = DOMAIN_MIN - minX;
			minX += shift;
			maxX += shift;
		}
		
		if (maxX > DOMAIN_MAX) {
			double shift = maxX - DOMAIN_MAX;
			maxX -= shift;
			minX -= shift;
		}
		
		if (minY < DOMAIN_MIN) {
			double shift = DOMAIN_MIN - minY;
			minY += shift;
			maxY += shift;
		}
		
		if (maxY > DOMAIN_MAX) {
			double shift = maxY - DOMAIN_MAX;
			maxY -= shift;
			minY -= shift;
		}
		
		domainMinX = minX;
		domainMaxX = maxX;
		domainMinY = minY;
		domainMaxY = maxY;
	}
	
	
	/**
	 * Getter for lower bound of x
	 * @return domainMinX
	 */
	public double getDomainMinX( ) {
		return domainMinX;
	}
	
	/**
	 * Getter for upper bound of x
	 * @return domainMaX
	 */
	public double getDomainMaxX( ) {
		return domainMaxX;
	}
	
	/**
	 * Getter for lower bound of y
	 * @return domainMinY
	 */
	public double getDomainMinY( ) {
		return domainMinY;
	}
	
	/**
	 * Getter for upper bound of y
	 * @return domainMaxX
	 */
	public double getDomainMaxY( ) {
		return domainMaxY;
	}
	
	/**
	 * Calculates the zoom level and returns it
	 * @return the zoom level
	 */
	public double getZoomPercent() {
		double width = domainMaxX-domainMinX;
		return (MAX_ZOOM / width) * 100.0;
	}
	
}