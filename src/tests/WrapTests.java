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
import picasso.parser.language.expressions.Addition;
import picasso.parser.language.expressions.Clamp;
import picasso.parser.language.expressions.Floor;
import picasso.parser.language.expressions.RGBColor;
import picasso.parser.language.expressions.Wrap;
import picasso.parser.language.expressions.X;
import picasso.parser.language.expressions.Y;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.chars.LeftParenToken;
import picasso.parser.tokens.chars.RightParenToken;
import picasso.parser.tokens.functions.WrapToken;

/**
 * Wrap tests
 * 
 * @author Rihards Paradnieks
 */
class WrapTests {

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
	public void testWrapEvaluation() {
		Wrap myTree = new Wrap(new X());

		// some straightforward tests
		// Imagine starting at 0, and you move 5 units in [-1,1] space
		// Then after moving first unit, you hit the boundary 1, and since you MOVE FURTHER, you
		// get wrapped to -1, and you move next 2 units to get back to 1. You have now moved 3 units,
		// but there are 2 more units to go, so you get wrapped to -1 again, move 2 units and you are back at 1.
		assertEquals(new RGBColor(1, 1, 1), myTree.evaluate(5, -3));
		assertEquals(new RGBColor(-1, -1, -1), myTree.evaluate(-3, 0));
		assertEquals(new RGBColor(-0.5, -0.5, -0.5), myTree.evaluate(1.5, -1.1));
		assertEquals(new RGBColor(0.3, 0.3, 0.3), myTree.evaluate(-1.7, 122));
		assertEquals(new RGBColor(-1, -1, -1), myTree.evaluate(-1, 122));
		assertEquals(new RGBColor(1, 1, 1), myTree.evaluate(1, -12));
		assertEquals(new RGBColor(0, 0, 0), myTree.evaluate(0, -0.32));
	}

	@Test
	public void wrapFunctionTests() {
		ExpressionTreeNode e = parser.makeExpression("wrap( x )");
		assertEquals(new Wrap(new X()), e);

		e = parser.makeExpression("wrap( x + y )");
		assertEquals(new Wrap(new Addition(new X(), new Y())), e);
	}

	@Test
	public void testToString() {
		ExpressionTreeNode wrap = new Wrap(new Y());
		assertEquals("Wrap(y)", wrap.toString());
	}

	@Test
	public void testEquals() {
		ExpressionTreeNode wrap = new Wrap(new Y());
		ExpressionTreeNode wrapSame = new Wrap(new Y());
		ExpressionTreeNode wrapDifferent = new Wrap(new X());
		ExpressionTreeNode clamp = new Clamp(new Y());
		ExpressionTreeNode floor = new Floor(new X());

		assertEquals(wrap, wrap);
		assertEquals(wrapSame, wrap);

		assertNotEquals(wrap, wrapDifferent);
		assertNotEquals(wrapDifferent, wrapSame);
		
		assertNotEquals(wrap, floor);
		assertNotEquals(clamp, wrap);

	}

	@Test
	public void testTokenizeBasicFunctionExpression() {
		String expression = "wrap(x)";
		List<Token> tokens = tokenizer.parseTokens(expression);
		assertEquals(new WrapToken(), tokens.get(0));
		assertEquals(new LeftParenToken(), tokens.get(1));
		assertEquals(new IdentifierToken("x"), tokens.get(2));
		assertEquals(new RightParenToken(), tokens.get(3));
	}

}
