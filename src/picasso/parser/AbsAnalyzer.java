package picasso.parser;


import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Abs;

/**
 * Handles parsing the absolute value function.
 * 
 * @author Rihards Paradnieks
 * 
 */
public class AbsAnalyzer extends UnaryFunctionAnalyzer {

	@Override
	public ExpressionTreeNode unaryFunction(ExpressionTreeNode param) {
		
		return new Abs(param);
	}

}
