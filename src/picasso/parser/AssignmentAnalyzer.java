package picasso.parser;

import java.util.Stack;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.Token;
import picasso.view.Frame;

/**
 * Handles parsing the "=" assignment sign
 * 
 * @author Bohdan Cherkai
 */
public class AssignmentAnalyzer implements SemanticAnalyzerInterface {
	@Override
	public ExpressionTreeNode generateExpressionTree(Stack<Token> tokens) {	
		//pops the equality sign
		tokens.pop();
		
		ExpressionTreeNode expr = SemanticAnalyzer.getInstance().generateExpressionTree(tokens);
		
		//check if the right side is an expression and not a null
		if (expr == null) {
			throw new ParseException("expected expression");
		}
		
		//check if the stack is empty to make sure the identifier has been passed
		if (tokens.size() == 0) {
			throw new ParseException("expected Variable Name");
		}
		
		
		Token variable = tokens.pop();
		
		if (variable instanceof IdentifierToken) {
			
			IdentifierToken variableToken = (IdentifierToken) variable;
			
			String variableName = variableToken.getName();
			
			if (variableName.equals("x") || variableName.equals("y")) {
				throw new ParseException("x and y cannot be used as assignment names");
			}
			
			IdentifierAnalyzer.setMapExpressionTreeNode(variableName, expr);
			
			Frame.updateTheDropDown();
			return expr;
		} else {
			throw new ParseException("Assignments must follow this format: variable = expression. Used " + variable + " as variable.");
		}
	}
}












