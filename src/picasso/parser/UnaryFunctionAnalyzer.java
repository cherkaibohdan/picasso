package picasso.parser;

import java.util.Stack;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.tokens.Token;

/**
 * Abstract class that parses a function that takes one expression as a parameter 
 * (works also for inverting (unary operator)).
 * 
 * @author Rihards Paradnieks
 * 
 */
public abstract class UnaryFunctionAnalyzer implements SemanticAnalyzerInterface {
	 
	@Override
	public ExpressionTreeNode generateExpressionTree(Stack<Token> tokens) {
		tokens.pop();
		
		ExpressionTreeNode param = SemanticAnalyzer.getInstance().generateExpressionTree(tokens);
		
        return unaryFunction(param);
	}
	
	abstract ExpressionTreeNode unaryFunction(ExpressionTreeNode param);

}
