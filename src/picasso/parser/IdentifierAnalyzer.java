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
	
	public static ExpressionTreeNode getMapExpressionTreeNode(String name) {
		return idToExpression.get(name);
	}
	
	//prevent excessive access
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
	

	
	
//	
//	//
//	//gets the copy of a map except X and Y
//	public static Map<String, ExpressionTreeNode> getTheMapCopyWithoutXandY(){
//		Map<String, ExpressionTreeNode> MapCopy = new HashMap<>(idToExpression);
//		MapCopy.remove("x");
//		MapCopy.remove("y");
//		Map<String, ExpressionTreeNode> MapCopyWithoutXandY = Map.copyOf(MapCopy);
//		return MapCopyWithoutXandY;
//	}
//	
//	
	
	
	
	
	
	
	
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
