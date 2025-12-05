package picasso.parser;

import java.util.Stack;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Image;
import picasso.parser.language.expressions.ImageWrap;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.ImageToken;
import picasso.parser.tokens.Token;

/**
 * Handles parsing the image wrap function.
 * 
 * @author Rihards Paradnieks
 * @editor Simon Lopez-Trujillo
 * 
 */
public class ImageWrapAnalyzer implements SemanticAnalyzerInterface {

	@Override
	public ExpressionTreeNode generateExpressionTree(Stack<Token> tokens) {
		tokens.pop(); // Remove the image wrap token
		// the parameters are the next tokens on the stack.
		// But, they need to be processed
		
		ExpressionTreeNode expr2 = SemanticAnalyzer.getInstance().generateExpressionTree(tokens);
		ExpressionTreeNode expr1 = SemanticAnalyzer.getInstance().generateExpressionTree(tokens);
		
		Token t = tokens.pop(); // either an ImageToken or an IdentifierToken should be next with assigned image
		// otherwise it should be an error
		
		String fileName;
		
		if (t instanceof ImageToken) {
			ImageToken imageToken = (ImageToken) t;	
			fileName = imageToken.getName();
		}
		
		else if (t instanceof IdentifierToken) {
			IdentifierToken identifierToken = (IdentifierToken) t;
			String id = identifierToken.getName();
			ExpressionTreeNode mapped = IdentifierAnalyzer.getMapExpressionTreeNode(id);
			
			if (!(mapped instanceof Image)) {
				throw new ParseException("\"" + id + "\" is not assigned an image." );
			}
			
			Image image = (Image) mapped;
			
			fileName = image.getName();
			
			// System.out.println(fileName); // for debugging
			
		}
		
		else {
			throw new ParseException("First argument to ImageWrap must be an Image string or a variable assigned an image"); 
		}
		
		return new ImageWrap(fileName, expr1, expr2);
	}

}
