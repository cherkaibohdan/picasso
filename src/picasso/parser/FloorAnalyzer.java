package picasso.parser;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Floor;

/**
 * Handles parsing the floor function.
 * 
 * @author Sara Sprenkle
 * 
 */
public class FloorAnalyzer extends UnaryFunctionAnalyzer {

	@Override
	public ExpressionTreeNode unaryFunction(ExpressionTreeNode param) {
		
		return new Floor(param);
	}

}
