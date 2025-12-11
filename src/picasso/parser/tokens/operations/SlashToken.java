package picasso.parser.tokens.operations;

import picasso.parser.language.CharConstants;
import picasso.parser.tokens.chars.CharToken;

/**
 * Represents the Slash (division) sign token
 * 
 * @author Bohdan Cherkai
 */
public class SlashToken extends CharToken implements OperationInterface {
	public SlashToken() {
		super(CharConstants.SLASH);
	}
	
	@Override
	public int getPrecedence() {
		return MULTIPLICATIVE_OPERATOR_PRECEDENCE;
	}
}