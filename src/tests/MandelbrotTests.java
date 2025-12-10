package tests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import java.util.List;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import picasso.parser.ExpressionTreeGenerator;
import picasso.parser.Tokenizer;
import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Ceil;
import picasso.parser.language.expressions.Mandelbrot;
import picasso.parser.language.expressions.RGBColor;
import picasso.parser.language.expressions.X;
import picasso.parser.tokens.NumberToken;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.chars.LeftParenToken;
import picasso.parser.tokens.chars.RightParenToken;
import picasso.parser.tokens.functions.MandelbrotToken;

/**
 * Mandelbrot tests
 * 
 * @author Rihards Paradnieks
 */
class MandelbrotTests {

	private static ExpressionTreeGenerator parser;
	private Tokenizer tokenizer;

	/**
	 * Just need to get the semantic analyzer once. Calling getInstance again
	 * doesn't get a new/fresh instance.
	 * 
	 * @throws java.lang.Exception
	 */
	@BeforeAll
	static void setUpBeforeClass() throws Exception {
		parser = new ExpressionTreeGenerator();
	}

	@BeforeEach
	public void setUp() throws Exception {
		tokenizer = new Tokenizer();
	}

	@Test
	public void testImageEvaluation() {
		
		Mandelbrot myTree = new Mandelbrot();
		
		assertEquals(new RGBColor(-1, -1, -1), myTree.evaluate(0, 0)); // never escapes so should be black
		
		
		assertEquals(new RGBColor(Math.cos(0.5*Math.PI*0.001), Math.sin(10*Math.PI*0.001), Math.cos(6*Math.PI*0.001)), myTree.evaluate(-1, -1)); // top left corner should escape immediately

	}

	@Test
	public void mandelbrotFunctionTests() {
		ExpressionTreeNode e = parser.makeExpression("mandelbrot()");
		assertEquals(new Mandelbrot(), e);

		e = parser.makeExpression("mandelbrot(100)");
		assertEquals(new Mandelbrot(100), e);
		
	}

	@Test
	public void testToString() {
		ExpressionTreeNode mandelbrot = new Mandelbrot(80);
		assertEquals("Mandelbrot(80)", mandelbrot.toString());
		
		mandelbrot = new Mandelbrot();
		assertEquals("Mandelbrot(1000)", mandelbrot.toString());
		
	}

	@Test
	public void testEquals() {
		ExpressionTreeNode mandelbrot = new Mandelbrot();
		ExpressionTreeNode mandelbrotSame = new Mandelbrot(1000);
		ExpressionTreeNode mandelbrotDifferent = new Mandelbrot(80);
		ExpressionTreeNode x = new X();
		ExpressionTreeNode ceil = new Ceil(new X());
		

		assertEquals(mandelbrot, mandelbrot);
		assertEquals(mandelbrot, mandelbrotSame);

		assertNotEquals(mandelbrot, mandelbrotDifferent);
		assertNotEquals(mandelbrotDifferent, mandelbrotSame);
		
		assertNotEquals(mandelbrot, x);
		assertNotEquals(mandelbrot, ceil);

	}

	@Test
	public void testTokenizeBasicFunctionExpression() {
		String expression = "mandelbrot(80)";
		List<Token> tokens = tokenizer.parseTokens(expression);
		
		assertEquals(new MandelbrotToken(), tokens.get(0));
		assertEquals(new LeftParenToken(), tokens.get(1));
		assertEquals(new NumberToken(80.0), tokens.get(2));
		assertEquals(new RightParenToken(), tokens.get(3));
		
		expression = "mandelbrot()";
		tokens = tokenizer.parseTokens(expression);
		assertEquals(new MandelbrotToken(), tokens.get(0));
		assertEquals(new LeftParenToken(), tokens.get(1));
		assertEquals(new RightParenToken(), tokens.get(2));
		
	}
	

}
