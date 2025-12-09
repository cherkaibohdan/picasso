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
		//gets the expression on the right side of the equals
		ExpressionTreeNode expr = SemanticAnalyzer.getInstance().generateExpressionTree(tokens);
		//check if the right side is an expression and not a null
		if (expr == null) {
			throw new ParseException("expected expression");
		}
		//check if the stack is empty to make sure the identifier has been passed
		if (tokens.size() == 0) {
			throw new ParseException("expected Variable Name");
		}
		
		//pops the variableToken and checks if it's an Identifier
		//check if there is something to pop
		//check is the variable is null
		Token variable = tokens.pop();
		//checks if the assignment follows the proper format
		if (variable instanceof IdentifierToken) {
			//casts it to the Identifier type so we can call the getName method
			IdentifierToken variableToken = (IdentifierToken) variable;
			//gets the variable name
			String variableName = variableToken.getName();
			//check if the variable is x or y
			if (variableName.equals("x") || variableName.equals("y")) {
				throw new ParseException("x and y cannot be used as assignment names");
			}
			//adds the key/value to the Map using a setter
			IdentifierAnalyzer.setMapExpressionTreeNode(variableName, expr);
			//calls the frame to update the dropDown
			Frame.updateTheDropDown();
			return expr;
		} else {
			throw new ParseException("Assignments must follow this format: variable = expression. Used " + variable + " as variable.");
		}
	}
}












