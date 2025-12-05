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
import picasso.parser.language.expressions.Ceil;
import picasso.parser.language.expressions.Clamp;
import picasso.parser.language.expressions.Floor;
import picasso.parser.language.expressions.RGBColor;
import picasso.parser.language.expressions.X;
import picasso.parser.language.expressions.Y;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.chars.LeftParenToken;
import picasso.parser.tokens.chars.RightParenToken;
import picasso.parser.tokens.functions.ClampToken;

/**
 * This organization doesn't take advantage of the @BeforeEach set up step, but
 * it may be easier to think about the tests this way. (Duplicates some tests
 * from other JUnit Test Classes.)
 * 
 * @author Simon Lopez-Trujillo
 */
class ClampTests {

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
	public void testClampEvaluation() {
		Clamp myTree = new Clamp(new X());

		// some straightforward tests
		assertEquals(new RGBColor(1, 1, 1), myTree.evaluate(3, -3));
		assertEquals(new RGBColor(0, 0, 0), myTree.evaluate(0, 0));
		assertEquals(new RGBColor(-0.6, -0.6, -0.6), myTree.evaluate(-0.6, -1.1));

		// test the ints; remember that y's value doesn't matter
		for (int i = -1; i <= 1; i++) {
			assertEquals(new RGBColor(i, i, i), myTree.evaluate(i, -i));
			assertEquals(new RGBColor(i, i, i), myTree.evaluate(i, i));
		}

		double[] testsPos = { 100, 3, 1, 1.00000001 };
		double[] testsNeg = { -100, -3, -1, -1.00000001 };

		for (double testVal1 : testsPos) {
			double clampOfTestVal1 = Math.clamp(testVal1, testVal1, testVal1);
			assertEquals(new RGBColor(1, 1, 1), myTree.evaluate(testVal1, -1));
		}	
		for (double testVal2 : testsNeg) {
			double clampOfTestVal2 = Math.clamp(testVal2, testVal2, testVal2);
			assertEquals(new RGBColor(-1, -1, -1), myTree.evaluate(testVal2, -1));
		}
	}

	@Test
	public void clampFunctionTests() {
		ExpressionTreeNode e = parser.makeExpression("clamp( x )");
		assertEquals(new Clamp(new X()), e);

		e = parser.makeExpression("clamp( x + y )");
		assertEquals(new Clamp(new Addition(new X(), new Y())), e);
	}

	@Test
	public void testToString() {
		ExpressionTreeNode clamp = new Clamp(new Y());
		assertEquals("Clamp(y)", clamp.toString());
	}

	@Test
	public void testEquals() {
		ExpressionTreeNode clamp = new Clamp(new Y());
		ExpressionTreeNode clampSame = new Clamp(new Y());
		ExpressionTreeNode clampDifferent = new Clamp(new X());
		ExpressionTreeNode ceil = new Ceil(new Y());
		ExpressionTreeNode floor = new Floor(new X());

		assertEquals(clamp, clamp);
		assertEquals(clampSame, clamp);

		assertNotEquals(clamp, clampDifferent);
		assertNotEquals(clampDifferent, clampSame);
		
		assertNotEquals(clamp, floor);
		assertNotEquals(clamp, ceil);

	}

	@Test
	public void testTokenizeBasicFunctionExpression() {
		String expression = "clamp(x)";
		List<Token> tokens = tokenizer.parseTokens(expression);
		assertEquals(new ClampToken(), tokens.get(0));
		assertEquals(new LeftParenToken(), tokens.get(1));
		assertEquals(new IdentifierToken("x"), tokens.get(2));
		assertEquals(new RightParenToken(), tokens.get(3));
	}

}
