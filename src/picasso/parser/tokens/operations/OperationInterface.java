package picasso.parser.tokens.operations;

/**
 * A marker interface
 * 
 * @author Rihards Paradnieks
 * 
 */
public interface OperationInterface {
	final int ASSIGNMENT_PRECEDENCE = 0;
	final int ADD_OR_SUBTRACT_PRECEDENCE = 1;
	final int MULTIPLICATIVE_OPERATOR_PRECEDENCE = 2;
	final int EXPONENTIATION_PRECEDENCE = 3;
	final int INVERT_PRECEDENCE = 4;
	
	
	
	int getPrecedence(); // every operator needs to override this for orders of operations

}
