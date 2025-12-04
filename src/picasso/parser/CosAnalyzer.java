package picasso.parser;
import picasso.parser.language.ExpressionTreeNode;//Help analyzer build & return expression tree nodes
import picasso.parser.language.expressions.Cos;//Gives access to the Cos expression class for the cosine function in the tree.
/**
 * Handles parsing the cosine function.
 * 
 * @author Philip Kwan
 * 
 */
public class CosAnalyzer extends UnaryFunctionAnalyzer {
	@Override
	public ExpressionTreeNode unaryFunction(ExpressionTreeNode param) {
		
		return new Cos(param);
	}
}