package picasso.parser;

import java.util.Stack;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.ImageClip;
import picasso.parser.tokens.ImageToken;
import picasso.parser.tokens.Token;

/**
 * Handles parsing the image clip function.
 * 
 * @author Rihards Paradnieks
 * 
 */
public class ImageClipAnalyzer implements SemanticAnalyzerInterface {

	@Override
	public ExpressionTreeNode generateExpressionTree(Stack<Token> tokens) {
		tokens.pop(); // Remove the image clip token
		// the parameters are the next tokens on the stack.
		// But, they need to be processed
		
		ExpressionTreeNode expr2 = SemanticAnalyzer.getInstance().generateExpressionTree(tokens);
		ExpressionTreeNode expr1 = SemanticAnalyzer.getInstance().generateExpressionTree(tokens);
		
		Token t = tokens.pop(); // should be the fileName now or the ImageToken
		if (!(t instanceof ImageToken)) {
			throw new ParseException("First argument to ImageClip must be an image string"); 
		}
		
		ImageToken imageToken = (ImageToken) t;
		return new ImageClip(imageToken.getName(), expr1, expr2);
	}

}
