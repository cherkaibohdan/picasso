package picasso.parser.language.expressions;

import java.util.Random;

import picasso.parser.language.ExpressionTreeNode;

/**
 * Represents a Random function in the Picasso language.
 * 
 * Generates a random function - returning the same color everywhere on the domain each time it is called
 * 
 * @author Rihards Paradnieks
 * 
 * 
 */
public class RandomFunction extends ExpressionTreeNode {
	
	private final RGBColor color;
	
	private static Random rnd = new Random();
	
	/**
	 * Constructs a random color, where each component is in
	 * [-1, 1) (1 excluded due to Random.nextDouble() excluding 1)
	 * but can hit values arbitrarily close to 1. 
	 */
	public RandomFunction() {
		double red = rnd.nextDouble() * 2 - 1;
		double green = rnd.nextDouble() * 2 - 1; 
		double blue = rnd.nextDouble() * 2 - 1; 
		
		color = new RGBColor(red, green, blue);
	}

	/**
	 * Evaluates the random function, giving same random color everywhere
	 * 
	 * @param x coordinate
	 * @param y coordinate
	 * @return random color no matter what x and y used to evaluate
	 */
	@Override
	public RGBColor evaluate(double x, double y) {
		return color;
	}

	@Override
	public String toString() {
		String classname = this.getClass().getName();
		return classname.substring(classname.lastIndexOf(".") + 1) + "()";
	}

	@Override
	public boolean equals(Object o) {
		if (o == this) {
			return true;
		}
		
		// instance of RandomFunction
		if (!(o instanceof RandomFunction)) {
			return false;
		}

		RandomFunction bo = (RandomFunction) o;

		// check if their expressions are equal
		if (!this.color.equals(bo.color)) {
			return false;
		}
		
		return true;
	}



}
