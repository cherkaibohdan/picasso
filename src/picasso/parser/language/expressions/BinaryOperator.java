package picasso.parser.language.expressions;

import picasso.parser.language.ExpressionTreeNode;

/**
 * Represents a binary operator that takes two expressions. 
 * 
 * @author Rihards Paradnieks
 *
 */
public abstract class BinaryOperator extends ExpressionTreeNode {

	ExpressionTreeNode expr1;
	ExpressionTreeNode expr2;

	/**
	 * 
	 * Binary operator constructor
	 * 
	 * @param expr1 - first (left) expression
	 * @param expr2 - second (right) expression
	 */
	public BinaryOperator(ExpressionTreeNode expr1, ExpressionTreeNode expr2) {
		this.expr1 = expr1;
		this.expr2 = expr2;
	}

	/**
	 * Returns the string representation of the binary operator in the format "<ClassName>:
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
		if (!(o instanceof BinaryOperator)) {
			return false;
		}

		// Make sure the objects are the same type

		if (o.getClass() != this.getClass()) {
			return false;
		}

		BinaryOperator bo = (BinaryOperator) o;

		// check if their expressions are equal
		if (!this.expr1.equals(bo.expr1)) {
			return false;
		}
		if (!this.expr2.equals(bo.expr2)) {
			return false;
		}
		
		return true;
	}

	static double catchNaNOrInf(double component) {
		if (Double.isNaN(component) || Double.isInfinite(component)) {
			component = 0.0;
		}
		return component;
	}
}
