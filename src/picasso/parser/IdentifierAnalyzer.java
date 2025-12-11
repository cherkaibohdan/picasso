package picasso.parser;

import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.X;
import picasso.parser.language.expressions.Y;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.Token;

/**
 * Handle an identifier token 
 * 
 * @author Sara Sprenkle
 *
 */
public class IdentifierAnalyzer implements SemanticAnalyzerInterface {

	private static Map<String, ExpressionTreeNode> idToExpression = new HashMap<String, ExpressionTreeNode>();

	static {
		// We always have x and y defined.
		idToExpression.put("x", new X());
		idToExpression.put("y", new Y());
	}
	
	/**
	 * gets an ExpressionTreeNode from the idToExpression map
	 * @param the assignment variable name
	 * @return the ExpressionTreeNode for that variable
	 */
	public static ExpressionTreeNode getMapExpressionTreeNode(String name) {
		return idToExpression.get(name);
	}
	
	//prevent excessive access
	/**
	 * sets a key/value pair of assignment variable name and associated ExpressionTreeNode in the idToExpression map
	 * @param assignment variable name
	 * @param assignment ExpressionTreeNode
	 */
	public static void setMapExpressionTreeNode(String name, ExpressionTreeNode expression) {
		//check that they don't set X or Y
		idToExpression.put(name, expression);
	}
	
	//clears the map
	public static void clearTheVariables() {
		idToExpression.clear();
		idToExpression.put("x", new X());
		idToExpression.put("y", new Y());
	}
	
	@Override
	public ExpressionTreeNode generateExpressionTree(Stack<Token> tokens) {
		IdentifierToken t = (IdentifierToken) tokens.pop();
		String id = t.getName();
		ExpressionTreeNode mapped = getMapExpressionTreeNode(id);
		if (mapped != null) {
			return mapped;
		}
		
		// Otherwise, unknown identifier and should throw a parseException
		throw new ParseException("Unknown identifier: \"" + id + "\"");
	}

}
