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
	 * 
	 * A place holder for a more interesting way to build the expression.
	 */
	private ExpressionTreeNode createExpression() {
		// Note, when you're testing, you can use the ExpressionTreeGenerator to
		// generate expression trees from strings, or you can create expression
		// objects directly (as in the commented statement below).

		//String test = "floor(y)";
		//String test = "x + y";

		ExpressionTreeGenerator expTreeGen = new ExpressionTreeGenerator();
		//Execute now uses expression when evaluating
		if (expressionInput != null) {
			expression = expressionInput.getText();
		}
		
		System.out.println(expression);
		return expTreeGen.makeExpression(expression);

		// return new Multiply( new X(), new Y() );
	}
}
