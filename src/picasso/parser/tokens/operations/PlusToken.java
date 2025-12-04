package picasso.parser.tokens.operations;

import picasso.parser.language.CharConstants;
import picasso.parser.tokens.chars.CharToken;

/**
 * Represents the plus sign token
 * 
 */
public class PlusToken extends CharToken implements OperationInterface {
	final int PLUS_PRECEDENCE = 1;
	
	public PlusToken() {
		super(CharConstants.PLUS);
	}
	
	@Override
	public int getPrecedence() {
		return PLUS_PRECEDENCE;
	}
}
