package tests;

import static org.junit.Assert.assertTrue;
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
import picasso.parser.language.expressions.Image;
import picasso.parser.language.expressions.ImageClip;
import picasso.parser.language.expressions.Multiplication;
import picasso.parser.language.expressions.PerlinColor;
import picasso.parser.language.expressions.RGBColor;
import picasso.parser.language.expressions.RandomFunction;
import picasso.parser.language.expressions.X;
import picasso.parser.language.expressions.Y;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.chars.CommaToken;
import picasso.parser.tokens.chars.LeftParenToken;
import picasso.parser.tokens.chars.RightParenToken;
import picasso.parser.tokens.functions.PerlinColorToken;
import picasso.parser.tokens.functions.RandomToken;

/**
 * Random function tests
 * 
 * @author Rihards Paradnieks
 */
class RandomTests {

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
	public void randomFunctionTests() {
		ExpressionTreeNode e = parser.makeExpression("random()");
		assertTrue(e instanceof RandomFunction);

		e = parser.makeExpression("random() + x");
		assertTrue(e instanceof Addition);
	}

	@Test
	public void testToString() {
		ExpressionTreeNode randomFunction = new RandomFunction();
		assertEquals("RandomFunction()", randomFunction.toString());
	}

	@Test
	public void testEquals() {
		ExpressionTreeNode random = new RandomFunction();
		ExpressionTreeNode randomSame = random;
		ExpressionTreeNode randomDifferent = new RandomFunction();
		ExpressionTreeNode x = new X();
		ExpressionTreeNode ceil = new Ceil(new X());
		

		assertEquals(random, random);
		assertEquals(randomSame, random);

		assertNotEquals(random, randomDifferent);
		assertNotEquals(randomDifferent, randomSame);
		
		assertNotEquals(random, x);
		assertNotEquals(random, ceil);

	}

	@Test
	public void testTokenizeBasicFunctionExpression() {
		String expression = "random()";
		List<Token> tokens = tokenizer.parseTokens(expression);
		
		assertEquals(new RandomToken(), tokens.get(0));
		assertEquals(new LeftParenToken(), tokens.get(1));
		assertEquals(new RightParenToken(), tokens.get(2));
		
	}
	

}
