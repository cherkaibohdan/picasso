package picasso.parser;

import java.util.Stack;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Mandelbrot;
import picasso.parser.tokens.NumberToken;
import picasso.parser.tokens.Token;

/**
 * Handles parsing a MandelBrot Fractal.
 * 
 * @author Rihards Paradnieks
 * 
 */
public class MandelbrotAnalyzer implements SemanticAnalyzerInterface {

	@Override
	public ExpressionTreeNode generateExpressionTree(Stack<Token> tokens) {
		tokens.pop();
		
		if (!tokens.isEmpty() && tokens.peek() instanceof NumberToken) { 
			NumberToken nt = (NumberToken) tokens.pop();
			double raw = nt.value();
			
			int iter = (int) Math.round(raw);
			
			return new Mandelbrot(iter);
		}
		
		return new Mandelbrot();
		
	}

}
