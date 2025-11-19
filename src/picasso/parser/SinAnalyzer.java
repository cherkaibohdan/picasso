package picasso.parser;
import java.util.Stack;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Cos;
import picasso.parser.language.expressions.Sin;
import picasso.parser.tokens.Token;

/**
 * Handles parsing the sine function
 * 
 * @author Leon Hoang
 */
public class SinAnalyzer extends UnaryFunctionAnalyzer {
	
	@Override
	public ExpressionTreeNode generateExpressionTree(Stack<Token> tokens) {
        tokens.pop(); // need to remove the SinToken
		// the parameter is the next token(s) on the stack.
		// But, it needs to be processed
        ExpressionTreeNode param = SemanticAnalyzer.getInstance().generateExpressionTree(tokens);
        return new Sin(param); //kept Sin
	}

}
