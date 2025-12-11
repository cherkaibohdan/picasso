package picasso.parser.tokens.operations;

import picasso.parser.language.CharConstants;
import picasso.parser.tokens.chars.CharToken;

/**
 * Represents the minus sign token
 * 
 * @author Rihards Paradnieks
 */
public class MinusToken extends CharToken implements OperationInterface {
	
	public MinusToken() {
		super(CharConstants.MINUS);
	}
	
	@Override
	public int getPrecedence() {
		return ADD_OR_SUBTRACT_PRECEDENCE;
	}
}
