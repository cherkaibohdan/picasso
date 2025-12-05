package picasso.parser;
import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Tan;

/**
 * Handles parsing the tangent function
 * 
 * @author Bohdan Cherkai
 */
public class TanAnalyzer extends UnaryFunctionAnalyzer {
	@Override
	public ExpressionTreeNode unaryFunction(ExpressionTreeNode param) {
		
		return new Tan(param);
	}

}
