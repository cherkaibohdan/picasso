package picasso.parser.tokens.operations;

import picasso.parser.language.CharConstants;
import picasso.parser.tokens.chars.CharToken;

/**
 * Represents the Star sign token
 * 
 * @author Philip Kwan
 */
public class StarToken extends CharToken implements OperationInterface {
	
	public StarToken() {
		super(CharConstants.STAR);
	}
	
	@Override
	public int getPrecedence() {
		return MULTIPLICATIVE_OPERATOR_PRECEDENCE;
	}
}