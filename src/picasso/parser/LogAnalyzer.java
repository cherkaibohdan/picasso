package picasso.parser;
import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Log;

/**
 * Handle parsing the log function
 * 
 * @author Leon Hoang
 */
public class LogAnalyzer extends UnaryFunctionAnalyzer {
	@Override
	public ExpressionTreeNode unaryFunction(ExpressionTreeNode param) {
		
		return new Log(param);
	}

}
