package picasso.parser;

import java.util.Stack;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Exponentiation;
import picasso.parser.tokens.Token;

/**
 * Handles parsing the caret or "exponentiation function". 
 * 
 * @author Philip Kwan
 * 
 */
public class CaretAnalyzer implements SemanticAnalyzerInterface {

	@Override
	public ExpressionTreeNode generateExpressionTree(Stack<Token> tokens) {
		tokens.pop(); // Remove the exponentiation token
		// the parameters are the next tokens on the stack.
		// But, they need to be processed
		
		ExpressionTreeNode right = SemanticAnalyzer.getInstance().generateExpressionTree(tokens);
		ExpressionTreeNode left = SemanticAnalyzer.getInstance().generateExpressionTree(tokens);
		
		return new Exponentiation(left, right);
	}

}