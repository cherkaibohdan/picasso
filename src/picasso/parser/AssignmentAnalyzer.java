package picasso.parser;

/**
 * Handles parsing the "=" or assignment sign
 * 
 * @author Bohdan Cherkai
 */
public class AssignmentAnalyzer implements SemanticAnalyzerInterface {

	@Override
	public ExpressionTreeNode generateExpressionTree(Stack<Token> tokens) {
		tokens.pop(); //Remove the assignment token
		//generate an expression tree for the right side (the actual mathematical expression)
		ExpressionTreeNode right = SemanticAnalyzer.getInstance().generateExpressionTree(tokens);
		//take care of the left side (the identifier token that will be saved in the memory)
		//ExpressionTreeNode left = token.pop() assignment identifier 
		//
	}
		//write the code for adding the key/value, name of the assignment identifier/value to the map.
		//
}
