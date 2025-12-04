package picasso.parser.tokens.operations;

import picasso.parser.language.CharConstants;
import picasso.parser.tokens.chars.CharToken;

/**
 * Represents the Mod sign token
 * 
 * @author Leon Hoang
 */
public class ModToken extends CharToken implements OperationInterface {
	final int MOD_PRECEDENCE = 2;
	
	public ModToken() {
		super(CharConstants.MOD);
	}

	@Override
	public int getPrecedence() {
		return MOD_PRECEDENCE;
	}

}
