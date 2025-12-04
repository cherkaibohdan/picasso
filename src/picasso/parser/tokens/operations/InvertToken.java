package picasso.parser.tokens.operations;

import picasso.parser.language.CharConstants;
import picasso.parser.tokens.chars.CharToken;

/**
 * Represents the invert unary operator token
 * 
 * @author Rihards Paradnieks
 */
public class InvertToken extends CharToken implements OperationInterface {
	final int INVERT_PRECEDENCE = 4;
	
	public InvertToken() {
		super(CharConstants.BANG);
	}
	
	@Override
	public int getPrecedence() {
		return INVERT_PRECEDENCE;
	}
}
