package picasso.parser.language.expressions;

import picasso.parser.language.ExpressionTreeNode;

/**
 * Represents an abstract class for the Perlin multi argument functions. 
 * 
 * 
 * @author Rihards Paradnieks
 *
 */
public abstract class PerlinFunction extends ExpressionTreeNode {
	
	ExpressionTreeNode expr1;
	ExpressionTreeNode expr2;
	

	/**
	 * PerlinFunction constructor
	 * 
	 * @param expr1 - first (left) expression
	 * @param expr2 - second (right) expression
	 */
	public PerlinFunction(ExpressionTreeNode expr1, ExpressionTreeNode expr2) {
		
		this.expr1 = expr1;
		this.expr2 = expr2;
	}
	

	/**
	 * Returns the string representation of the perlin function in the format "<ClassName>:
	 * <expression1, expression2>"
	 * 
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		String classname = this.getClass().getName();
		return classname.substring(classname.lastIndexOf(".") + 1) + "(" + expr1 + ", " + expr2 + ")";
	}

	@Override
	public boolean equals(Object o) {
		if (o == this) {
			return true;
		}
		
		// instance of BinaryOperator
		if (!(o instanceof PerlinFunction)) {
			return false;
		}

		// Make sure the objects are the same type

		if (o.getClass() != this.getClass()) {
			return false;
		}

		PerlinFunction bo = (PerlinFunction) o;

		// check if their expressions are equal
		if (!this.expr1.equals(bo.expr1)) {
			return false;
		}
		if (!this.expr2.equals(bo.expr2)) {
			return false;
		}
		
		return true;
	}



}
