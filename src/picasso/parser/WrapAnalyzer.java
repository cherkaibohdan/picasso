package picasso.parser;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Wrap;

/**
 * Handles parsing the ceiling function.
 * 
 * @author Simon Lopez-Trujillo
 * 
 */
public class WrapAnalyzer extends UnaryFunctionAnalyzer {

	@Override
	public ExpressionTreeNode unaryFunction(ExpressionTreeNode param) {
		
		return new Wrap(param);
	}
}
