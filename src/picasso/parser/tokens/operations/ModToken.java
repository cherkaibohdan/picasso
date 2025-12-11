package picasso.parser.tokens.operations;

import picasso.parser.language.CharConstants;
import picasso.parser.tokens.chars.CharToken;

/**
 * Represents the Mod sign token
 * 
 * @author Leon Hoang
 */
public class ModToken extends CharToken implements OperationInterface {
	
	public ModToken() {
		super(CharConstants.MOD);
	}

	@Override
	public int getPrecedence() {
		return MULTIPLICATIVE_OPERATOR_PRECEDENCE;
	}

}
