package picasso.parser.tokens.operations;
import picasso.parser.language.CharConstants;
import picasso.parser.tokens.chars.CharToken;

/**
 * Represents the Assignment token
 * 
 * @author Bohdan Cherkai
 */

public class AssignmentToken extends CharToken implements OperationInterface{
	final int ASSIGNMENT_PRECEDENCE = 0;
	
	public AssignmentToken() {
		super(CharConstants.EQUAL);
	}
	
	@Override
	public int getPrecedence() {
		return ASSIGNMENT_PRECEDENCE;
	}

}
