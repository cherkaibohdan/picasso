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
		
		if (tokens.isEmpty()) { // there is no iter count specified -> uses default @ 1000
			return new Mandelbrot();
		}
		
		Token param = tokens.pop();
		
		if (!(param instanceof NumberToken)) {
			throw new ParseException("Mandlebrot iteration count must be a number, e.g., mandlebrot(200)");
		}
		
		NumberToken nt = (NumberToken) param;
		double raw = nt.value();
		
		int iter = (int) Math.round(raw);
		
		return new Mandelbrot(iter);
	}

}
