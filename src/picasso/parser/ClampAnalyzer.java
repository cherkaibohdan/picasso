package picasso.parser;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Clamp;

/**
 * Handles parsing the ceiling function.
 * 
 * @author Sara Sprenkle
 * @author Simon Lopez-Trujillo
 * 
 */
public class ClampAnalyzer extends UnaryFunctionAnalyzer {

	@Override
	public ExpressionTreeNode unaryFunction(ExpressionTreeNode param) {
		
		return new Clamp(param);
	}

}
