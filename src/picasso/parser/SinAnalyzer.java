package picasso.parser;
import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Sin;

/**
 * Handles parsing the sine function
 * 
 * @author Leon Hoang
 */
public class SinAnalyzer extends UnaryFunctionAnalyzer {
	
	@Override
	public ExpressionTreeNode unaryFunction(ExpressionTreeNode param) {
		
		return new Sin(param);
	}

}
