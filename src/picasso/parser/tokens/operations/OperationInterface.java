package picasso.parser.tokens.operations;

/**
 * A marker interface
 * 
 * @author Rihards Paradnieks
 * 
 */
public interface OperationInterface {
	
	int getPrecedence(); // every operator needs to override this for orders of operations

}
