package picasso.parser.tokens.operations;

import picasso.parser.language.CharConstants;
import picasso.parser.tokens.chars.CharToken;

/**
 * Represents the Star sign token
 *  * @author Philip Kwan

 */
public class StarToken extends CharToken implements OperationInterface {
	final int STAR_PRECEDENCE = 2;
	
	public StarToken() {
		super(CharConstants.STAR);
	}
	
	@Override
	public int getPrecedence() {
		return STAR_PRECEDENCE;
	}
}