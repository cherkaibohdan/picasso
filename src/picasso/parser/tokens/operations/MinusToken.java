package picasso.parser.tokens.operations;

import picasso.parser.language.CharConstants;
import picasso.parser.tokens.chars.CharToken;

/**
 * Represents the minus sign token
 * 
 * @author Rihards Paradnieks
 */
public class MinusToken extends CharToken implements OperationInterface {
	final int MINUS_PRECEDENCE = 1;
	
	public MinusToken() {
		super(CharConstants.MINUS);
	}
	
	@Override
	public int getPrecedence() {
		return MINUS_PRECEDENCE;
	}
}
