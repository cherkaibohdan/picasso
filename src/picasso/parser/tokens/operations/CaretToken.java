package picasso.parser.tokens.operations;

import picasso.parser.language.CharConstants;
import picasso.parser.tokens.chars.CharToken;

/**
 * Represents the Caret sign token
 *  * @author Philip Kwan

 */
public class CaretToken extends CharToken implements OperationInterface {
	final int CARET_PRECEDENCE = 3;
	
	public CaretToken() {
		super(CharConstants.CARET);
	}
	
	@Override
	public int getPrecedence() {
		return CARET_PRECEDENCE;
	}
}