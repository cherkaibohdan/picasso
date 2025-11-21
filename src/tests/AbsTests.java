package tests;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import picasso.parser.ExpressionTreeGenerator;
import picasso.parser.Tokenizer;
import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Abs;
import picasso.parser.language.expressions.RGBColor;
import picasso.parser.language.expressions.X;
import picasso.parser.language.expressions.Y;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.chars.LeftParenToken;
import picasso.parser.tokens.chars.RightParenToken;
import picasso.parser.language.expressions.Floor;
import picasso.parser.language.expressions.Sin;
import picasso.parser.language.expressions.Addition;
import picasso.parser.tokens.functions.AbsToken;


/**
 * Abs tests 
 * 
 * @author Rihards Paradnieks
 */
public class AbsTests {

	private ExpressionTreeGenerator parser;
	private Tokenizer tokenizer;

	/**
	 * @throws java.lang.Exception
	 */
	@BeforeEach
	void setUp() throws Exception {
		parser = new ExpressionTreeGenerator();
		tokenizer = new Tokenizer();
	}
	
	@Test
	public void absFunctionTests() {
		ExpressionTreeNode e = parser.makeExpression("abs(x)");
		assertEquals(new Abs(new X()), e);

		e = parser.makeExpression("abs(y+x)");
		assertEquals(new Abs(new Addition(new Y(), new X())), e);
		
		e = parser.makeExpression("abs(floor(sin(x+y)))");
		assertEquals(new Abs(new Floor(new Sin(new Addition(new X(), new Y())))), e);
	}
	@Test
	public void testAbsEvaluation() {
		Abs myTree = new Abs(new X());

		// some straightforward tests
		assertEquals(new RGBColor(3, 3, 3), myTree.evaluate(-3, -1));
		assertEquals(new RGBColor(2, 2, 2), myTree.evaluate(2, -1));
		assertEquals(new RGBColor(.3,.3, .3), myTree.evaluate(-.3, 5));

		// test the ints; remember that y's value doesn't matter
		for (int i = -1; i <= 1; i++) {
			double absOfi = Math.abs(i);
			assertEquals(new RGBColor(absOfi, absOfi, absOfi), myTree.evaluate(i, -i));
			assertEquals(new RGBColor(absOfi, absOfi, absOfi), myTree.evaluate(i, i));
		}

		


		double[] tests = { -.7, -.00001, .000001, .5 };

		for (double testVal : tests) {
			double absOfTestVal = Math.abs(testVal);
			assertEquals(new RGBColor(absOfTestVal, absOfTestVal, absOfTestVal), myTree.evaluate(testVal, -1));
			assertEquals(new RGBColor(absOfTestVal, absOfTestVal, absOfTestVal),
					myTree.evaluate(testVal, testVal));
		}
	}
	
	@Test
	void testParseAbs() {
		String expression = "abs(x)";
		List<Token> tokens = tokenizer.parseTokens(expression);

		assertEquals(new AbsToken(), tokens.get(0));
		assertEquals(new LeftParenToken(), tokens.get(1));
		assertEquals(new IdentifierToken("x"), tokens.get(2));
		assertEquals(new RightParenToken(), tokens.get(3));
	}
	
	@Test
	public void testToString() {
		ExpressionTreeNode abs = new Abs(new Y());
		assertEquals("Abs(y)", abs.toString());
	}
	
	@Test
	public void testEquals() {
		ExpressionTreeNode abs = new Abs(new Y());
		ExpressionTreeNode absSame = new Abs(new Y());
		ExpressionTreeNode absDifferent = new Abs(new X());
		ExpressionTreeNode addition = new Addition(new X(), new Y());
		ExpressionTreeNode sine = new Sin(new X());

		assertEquals(abs, abs);
		assertEquals(absSame, abs);

		assertNotEquals(abs, absDifferent);
		assertNotEquals(absDifferent, absSame);
		
		assertNotEquals(abs, addition);
		assertNotEquals(abs, sine);

		// should have some more tests, e.g., that another unary function doesn't equal
		// Abs
	}
}


