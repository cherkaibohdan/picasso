package picasso.parser.language.expressions;

import picasso.parser.language.ExpressionTreeNode;

/**
 * Represents an abstract class for the image multi argument functions. 
 * 
 * 
 * @author Rihards Paradnieks
 *
 */
public abstract class ImageFunction extends ExpressionTreeNode {
	
	String fileName;
	ExpressionTreeNode expr1;
	ExpressionTreeNode expr2;
	
	Image image;
	double width;
	double height;
	

	/**
	 * ImageFunction constructor
	 * 
	 * @param fileName - the file name, string
	 * @param expr1 - first (left) expression
	 * @param expr2 - second (right) expression
	 */
	public ImageFunction(String fileName, ExpressionTreeNode expr1, ExpressionTreeNode expr2) {
		
		this.fileName = fileName;
		this.expr1 = expr1;
		this.expr2 = expr2;
		
		this.image = new Image(fileName);
		this.width = image.getSize().getWidth();
		this.height = image.getSize().getHeight();
		
		
	}
	
	

	/**
	 * Returns the string representation of the binary operator in the format "<ClassName>:
	 * <fileName, expression1, expression2>"
	 * 
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		String classname = this.getClass().getName();
		return classname.substring(classname.lastIndexOf(".") + 1) + "(" + fileName + ", " + expr1 + ", " + expr2 + ")";
	}

	@Override
	public boolean equals(Object o) {
		if (o == this) {
			return true;
		}
		
		// instance of BinaryOperator
		if (!(o instanceof ImageFunction)) {
			return false;
		}

		// Make sure the objects are the same type

		if (o.getClass() != this.getClass()) {
			return false;
		}

		ImageFunction bo = (ImageFunction) o;

		// check if all parameters are equal
		if (!this.expr1.equals(bo.expr1)) {
			return false;
		}
		if (!this.expr2.equals(bo.expr2)) {
			return false;
		}
		
		if (!this.fileName.equals(bo.fileName)) {
			return false;
		}
		
		return true;
	}

}
