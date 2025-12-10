package tests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import java.util.List;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import picasso.model.ImprovedNoise;
import picasso.parser.ExpressionTreeGenerator;
import picasso.parser.Tokenizer;
import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Addition;
import picasso.parser.language.expressions.Ceil;
import picasso.parser.language.expressions.Multiplication;
import picasso.parser.language.expressions.PerlinBW;
import picasso.parser.language.expressions.RGBColor;
import picasso.parser.language.expressions.X;
import picasso.parser.language.expressions.Y;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.chars.CommaToken;
import picasso.parser.tokens.chars.LeftParenToken;
import picasso.parser.tokens.chars.RightParenToken;
import picasso.parser.tokens.functions.PerlinBWToken;

/**
 * PerlinBW tests
 * 
 * @author Rihards Paradnieks
 */
class PerlinBWTests {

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
	public void testPerlinBWEvaluation() {
		
		PerlinBW myTree = new PerlinBW(new X(), new Y());
		
		for (int j = -1; j <= 1; j++) {
			for (int i = -1; i <= 1; i++) {
				double grey = ImprovedNoise.noise(j + i, j + i, j + i);
				RGBColor expected = new RGBColor(grey, grey, grey);	
				assertEquals(expected, myTree.evaluate(j, i));
			}
		}
	}
	
	@Test
	public void perlinBWFunctionTests() {
		ExpressionTreeNode e = parser.makeExpression("perlinBW(x,y)");
		assertEquals(new PerlinBW(new X(), new Y()), e);

		e = parser.makeExpression("perlinBW(x,y) + x");
		assertEquals(new Addition(new PerlinBW(new X(), new Y()), new X()), e);
		
		e = parser.makeExpression("perlinBW(x+y,y) * x");
		assertEquals(new Multiplication(new PerlinBW(new Addition(new X(), new Y()), new Y()), new X()), e);
	}

	@Test
	public void testToString() {
		ExpressionTreeNode perlinBW = new PerlinBW(new X(), new Y());
		assertEquals("PerlinBW(x, y)", perlinBW.toString());
	}

	@Test
	public void testEquals() {
		ExpressionTreeNode perlinBW = new PerlinBW(new X(), new Y());
		ExpressionTreeNode perlinBWSame = new PerlinBW(new X(), new Y());
		ExpressionTreeNode perlinBWDifferent = new PerlinBW(new Y(), new X());
		ExpressionTreeNode x = new X();
		ExpressionTreeNode ceil = new Ceil(new X());
		

		assertEquals(perlinBW, perlinBW);
		assertEquals(perlinBWSame, perlinBW);

		assertNotEquals(perlinBW, perlinBWDifferent);
		assertNotEquals(perlinBWDifferent, perlinBWSame);
		
		assertNotEquals(perlinBW, x);
		assertNotEquals(perlinBW, ceil);

	}

	@Test
	public void testTokenizeBasicFunctionExpression() {
		String expression = "perlinBW(x,y)";
		List<Token> tokens = tokenizer.parseTokens(expression);
		
		assertEquals(new PerlinBWToken(), tokens.get(0));
		assertEquals(new LeftParenToken(), tokens.get(1));
		assertEquals(new IdentifierToken("x"), tokens.get(2));
		assertEquals(new CommaToken(), tokens.get(3));
		assertEquals(new IdentifierToken("y"), tokens.get(4));
		assertEquals(new RightParenToken(), tokens.get(5));
		
		ExpressionTreeNode e = parser.makeExpression("perlinBW(x,y)");
		assertEquals(new PerlinBW(new X(), new Y()), e);
		
	}
	

}
