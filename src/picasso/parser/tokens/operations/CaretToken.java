package picasso.parser.tokens.operations;

import picasso.parser.language.CharConstants;
import picasso.parser.tokens.chars.CharToken;

/**
 * Represents the Caret sign token
 *  
 * @author Philip Kwan
 */
public class CaretToken extends CharToken implements OperationInterface {
	
	public CaretToken() {
		super(CharConstants.CARET);
	}
	
	@Override
	public int getPrecedence() {
		return EXPONENTIATION_PRECEDENCE;
	}
}