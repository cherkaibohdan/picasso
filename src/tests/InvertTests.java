package tests;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import picasso.parser.ExpressionTreeGenerator;
import picasso.parser.SemanticAnalyzer;
import picasso.parser.Tokenizer;
import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Clamp;
import picasso.parser.language.expressions.Floor;
import picasso.parser.language.expressions.Invert;
import picasso.parser.language.expressions.Addition;
import picasso.parser.language.expressions.Ceil;
import picasso.parser.language.expressions.RGBColor;
import picasso.parser.language.expressions.X;
import picasso.parser.language.expressions.Y;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.chars.LeftParenToken;
import picasso.parser.tokens.chars.RightParenToken;
import picasso.parser.tokens.functions.ClampToken;
import picasso.parser.tokens.operations.InvertToken;
import picasso.parser.tokens.operations.PlusToken;

/**
 * Invert tests
 * 
 * @author Rihards Paradnieks
 */
class InvertTests {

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
	public void testInvertEvaluation() {
		Invert myTree = new Invert(new X());

		// some straightforward tests
		assertEquals(new RGBColor(4, 4, 4), myTree.evaluate(-4, 2));
		assertEquals(new RGBColor(0, 0, 0), myTree.evaluate(0, 0));
		assertEquals(new RGBColor(-0.6, -0.6, -0.6), myTree.evaluate(0.6, -1.1));
		assertEquals(new RGBColor(0.5, 0.5, 0.5), myTree.evaluate(-0.5, 0));

	}

	@Test
	public void invertFunctionTests() {
		ExpressionTreeNode e = parser.makeExpression("!x ");
		assertEquals(new Invert(new X()), e);

		e = parser.makeExpression("!x + y ");
		assertEquals(new Addition(new Invert(new X()), new Y()), e);
		
		e = parser.makeExpression("!(x+y)");
		assertEquals(new Invert(new Addition(new X(), new Y())), e);
	}

	@Test
	public void testToString() {
		ExpressionTreeNode invert = new Invert(new Y());
		assertEquals("Invert(y)", invert.toString());
	}

	@Test
	public void testEquals() {
		ExpressionTreeNode invert = new Invert(new Y());
		ExpressionTreeNode invertSame = new Invert(new Y());
		ExpressionTreeNode invertDifferent = new Invert(new X());
		ExpressionTreeNode ceil = new Ceil(new Y());
		ExpressionTreeNode floor = new Floor(new X());

		assertEquals(invert, invert);
		assertEquals(invertSame, invert);

		assertNotEquals(invert, invertDifferent);
		assertNotEquals(invertDifferent, invertSame);
		
		assertNotEquals(invert, floor);
		assertNotEquals(invert, ceil);

	}

	@Test
	public void testTokenizeBasicFunctionExpression() {
		String expression = "!x+y";
		List<Token> tokens = tokenizer.parseTokens(expression);
		assertEquals(new InvertToken(), tokens.get(0));
		assertEquals(new IdentifierToken("x"), tokens.get(1));
		assertEquals(new PlusToken(), tokens.get(2));
		assertEquals(new IdentifierToken("y"), tokens.get(3));
	}
	

}
