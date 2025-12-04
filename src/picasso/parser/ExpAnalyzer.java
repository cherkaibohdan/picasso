package picasso.parser;
import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Exp;

/**
 * Handles parsing the exponential function
 * 
 * @author Leon Hoang
 */
public class ExpAnalyzer extends UnaryFunctionAnalyzer {
	@Override
	public ExpressionTreeNode unaryFunction(ExpressionTreeNode param) {
		
		return new Exp(param);
	}

}
