package picasso.parser;
import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Atan;

/**
 * Handles parsing the arc tangent function
 * 
 * @author Leon Hoang
 */
public class AtanAnalyzer extends UnaryFunctionAnalyzer {
	@Override
	public ExpressionTreeNode unaryFunction(ExpressionTreeNode param) {
		
		return new Atan(param);
		}

}
