package picasso.parser.tokens.operations;

import picasso.parser.language.CharConstants;
import picasso.parser.tokens.chars.CharToken;

/**
 * Represents the Slash sign token
 *  * @author Bohdan Cherkai

 */
public class SlashToken extends CharToken implements OperationInterface {
	final int SLASH_PRECEDENCE = 2;
	
	public SlashToken() {
		super(CharConstants.SLASH);
	}
	
	@Override
	public int getPrecedence() {
		return SLASH_PRECEDENCE;
	}
}