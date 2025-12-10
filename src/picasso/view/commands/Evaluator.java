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
 */
public class Evaluator implements Command<Pixmap> {
	public static final double DOMAIN_MIN = -1;
	public static final double DOMAIN_MAX = 1;
	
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
				double evalY = imageToDomainScale(imageY, size.height);
				for (int imageX = 0; imageX < size.width; imageX++) {
					double evalX = imageToDomainScale(imageX, size.width);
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
	 * Convert from image space to domain space.
	 */
	protected double imageToDomainScale(int value, int bounds) {
		double range = DOMAIN_MAX - DOMAIN_MIN;
		return ((double) value / bounds) * range + DOMAIN_MIN;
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
	    System.out.println(expression);
	    return expTreeGen.makeExpression(expression);//returns the resulting expression
	}

}
