package picasso.parser;
import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Invert;
/**
 * Handles parsing the invert unary operator.
 * 
 * @author Rihards Paradnieks
 * 
 */
public class InvertAnalyzer extends UnaryFunctionAnalyzer {
	@Override
	public ExpressionTreeNode unaryFunction(ExpressionTreeNode param) {
		
		return new Invert(param);
	}
}