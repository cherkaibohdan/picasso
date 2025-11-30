package picasso.parser;

import java.util.Stack;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Image;
import picasso.parser.tokens.ImageToken;
import picasso.parser.tokens.Token;

/**
 * Handles parsing image.
 * 
 * @author Rihards Paradnieks
 * 
 */
public class ImageAnalyzer implements SemanticAnalyzerInterface {

	@Override
	public ExpressionTreeNode generateExpressionTree(Stack<Token> tokens) {
		ImageToken imageToken = (ImageToken) tokens.pop(); // cast the token as ImageToken
		
		return new Image(imageToken.getName());
	}

}
