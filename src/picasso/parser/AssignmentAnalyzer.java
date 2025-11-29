package picasso.parser;

import java.util.Stack;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.Token;

/**
 * Handles parsing the "=" or assignment sign
 * 
 * @author Bohdan Cherkai
 */
public class AssignmentAnalyzer implements SemanticAnalyzerInterface {
	@Override
	public ExpressionTreeNode generateExpressionTree(Stack<Token> tokens) {
		//pops the equality sign
		tokens.pop();
		//gets the expression on the right side of the equals
		ExpressionTreeNode expr = SemanticAnalyzer.getInstance().generateExpressionTree(tokens);
		//pops the variableToken and casts it to the Identifier type so we can call the getName method
		IdentifierToken variableToken = (IdentifierToken) tokens.pop();
		//gets the variable name
		String variableName = variableToken.getName();
		//adds the key/value to the Map
		IdentifierAnalyzer.idToExpression.put(variableName, expr);
		
		
		
		//TO-DO: what if the user passes in sin = 2
		//what about 2 = a 
		//it doesn't actually need to return anything since we don't paint the assignment, but this method requires a return 
		return expr;
	}
}
