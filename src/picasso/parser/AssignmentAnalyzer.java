package picasso.parser;

import java.util.Stack;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.Token;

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
		//gets the expression on the right side of the equals
		ExpressionTreeNode expr = SemanticAnalyzer.getInstance().generateExpressionTree(tokens);
		//pops the variableToken and checks if it's an Identifier
		Token variable = tokens.pop();
		//checks if the assignment follows the proper format
		if (variable instanceof IdentifierToken) {
			//casts it to the Identifier type so we can call the getName method
			IdentifierToken variableToken = (IdentifierToken) variable;
			//gets the variable name
			String variableName = variableToken.getName();
			//check if the variable is x or y
			if (variableName.equals("x") || variableName.equals("y")) {
				throw new IllegalArgumentException("x and y cannot be used in assignments");
			}
			//adds the key/value to the Map
			IdentifierAnalyzer.idToExpression.put(variableName, expr);
			//it doesn't actually need to return anything since we don't paint the assignment, but this method requires a return 
			return expr;
		} else {
			throw new IllegalArgumentException("assignment must follow this format: variable = expression");
		}
	}
}
