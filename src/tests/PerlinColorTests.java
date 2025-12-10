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
import picasso.parser.language.expressions.PerlinColor;
import picasso.parser.language.expressions.RGBColor;
import picasso.parser.language.expressions.X;
import picasso.parser.language.expressions.Y;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.chars.CommaToken;
import picasso.parser.tokens.chars.LeftParenToken;
import picasso.parser.tokens.chars.RightParenToken;
import picasso.parser.tokens.functions.PerlinColorToken;

/**
 * PerlinColor tests
 * 
 * @author Rihards Paradnieks
 */
class PerlinColorTests {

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
	public void testPerlinColorEvaluation() {
		
		PerlinColor myTree = new PerlinColor(new X(), new Y());
		
		assertEquals(new RGBColor(ImprovedNoise.noise(0.3, 0.3, 0), ImprovedNoise.noise(-0.8, -0.8, 0), ImprovedNoise.noise(0.1, 0.1, 0)), myTree.evaluate(0, 0));
		assertEquals(new RGBColor(ImprovedNoise.noise(-1+0.3, 1+0.3, 0), ImprovedNoise.noise(-1-0.8, 1-0.8, 0), ImprovedNoise.noise(-1+0.1, 1+0.1, 0)), myTree.evaluate(-1, 1));
		assertEquals(new RGBColor(ImprovedNoise.noise(1+0.3, -1+0.3, 0), ImprovedNoise.noise(1-0.8, -1-0.8, 0), ImprovedNoise.noise(1+0.1, -1+0.1, 0)), myTree.evaluate(1, -1));
		

	}
	
	@Test
	public void perlinColorFunctionTests() {
		ExpressionTreeNode e = parser.makeExpression("perlinColor(x,y)");
		assertEquals(new PerlinColor(new X(), new Y()), e);

		e = parser.makeExpression("perlinColor(x,y) + x");
		assertEquals(new Addition(new PerlinColor(new X(), new Y()), new X()), e);
		
		e = parser.makeExpression("perlinColor(x+y,y) * x");
		assertEquals(new Multiplication(new PerlinColor(new Addition(new X(), new Y()), new Y()), new X()), e);
	}

	@Test
	public void testToString() {
		ExpressionTreeNode perlinColor = new PerlinColor(new X(), new Y());
		assertEquals("PerlinColor(x, y)", perlinColor.toString());
	}

	@Test
	public void testEquals() {
		ExpressionTreeNode perlinColor = new PerlinColor(new X(), new Y());
		ExpressionTreeNode perlinColorSame = new PerlinColor(new X(), new Y());
		ExpressionTreeNode perlinColorDifferent = new PerlinColor(new Y(), new X());
		ExpressionTreeNode x = new X();
		ExpressionTreeNode ceil = new Ceil(new X());
		

		assertEquals(perlinColor, perlinColor);
		assertEquals(perlinColorSame, perlinColor);

		assertNotEquals(perlinColor, perlinColorDifferent);
		assertNotEquals(perlinColorDifferent, perlinColorSame);
		
		assertNotEquals(perlinColor, x);
		assertNotEquals(perlinColor, ceil);

	}

	@Test
	public void testTokenizeBasicFunctionExpression() {
		String expression = "perlinColor(x,y)";
		List<Token> tokens = tokenizer.parseTokens(expression);
		
		assertEquals(new PerlinColorToken(), tokens.get(0));
		assertEquals(new LeftParenToken(), tokens.get(1));
		assertEquals(new IdentifierToken("x"), tokens.get(2));
		assertEquals(new CommaToken(), tokens.get(3));
		assertEquals(new IdentifierToken("y"), tokens.get(4));
		assertEquals(new RightParenToken(), tokens.get(5));
		
		ExpressionTreeNode e = parser.makeExpression("perlinColor(x,y)");
		assertEquals(new PerlinColor(new X(), new Y()), e);
		
	}
	

}
