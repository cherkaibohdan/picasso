package tests;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import picasso.parser.ExpressionTreeGenerator;
import picasso.parser.Tokenizer;
import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Atan;
import picasso.parser.language.expressions.Tan;
import picasso.parser.language.expressions.Abs;
import picasso.parser.language.expressions.Addition;
import picasso.parser.language.expressions.RGBColor;
import picasso.parser.language.expressions.Sin;
import picasso.parser.language.expressions.X;
import picasso.parser.language.expressions.Y;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.chars.LeftParenToken;
import picasso.parser.tokens.chars.RightParenToken;
import picasso.parser.tokens.functions.AtanToken;

/**
 * 
 * @author Leon Hoang
 */
class AtanTests {

	private static ExpressionTreeGenerator parser;
	private Tokenizer tokenizer;

	/**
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
	public void testAtanEvaluation() {
		Atan myTree = new Atan(new X());
		
		// some straightforward tests
		assertEquals(new RGBColor(0, 0, 0), myTree.evaluate(0, -1)); // atan(0) = 0
		double atan1 = Math.atan(1);
		assertEquals(new RGBColor(atan1, atan1, atan1), myTree.evaluate(1, .5));
		double atanNeg1 = Math.atan(-1);
		assertEquals(new RGBColor(atanNeg1, atanNeg1, atanNeg1), myTree.evaluate(-1, -1));
		
		// test several values 
		double[] tests = {-1, -.5, 0, .5, 1, Math.PI / 2, Math.PI};
		for (double testVal : tests) {
			double atanOfTestVal = Math.atan(testVal);
			assertEquals(new RGBColor(atanOfTestVal, atanOfTestVal, atanOfTestVal),
					myTree.evaluate(testVal, -.7));
			assertEquals(new RGBColor(atanOfTestVal, atanOfTestVal, atanOfTestVal),
					myTree.evaluate(testVal, testVal));	
		}
	}
	
	@Test
	public void atanFunctionTests() {
		ExpressionTreeNode e = parser.makeExpression("atan(x)");
		assertEquals(new Atan(new X()), e);
		
		e = parser.makeExpression("atan(y)");
		assertEquals(new Atan(new Y()), e);
		
		e = parser.makeExpression("atan(x + y)");
		assertEquals(new Atan(new Addition(new X(), new Y())), e);
	}
	
	@Test
	public void testToString() {
		ExpressionTreeNode atanY = new Atan(new Y());
		assertEquals("Atan(y)", atanY.toString());
		
		ExpressionTreeNode atanX = new Atan(new X());
		assertEquals("Atan(x)", atanX.toString());
	}
	
	@Test
	public void testEquals() {
		ExpressionTreeNode atan = new Atan(new Y());
		ExpressionTreeNode atanSame = new Atan(new Y());
		ExpressionTreeNode atanDifferent = new Atan(new X());
		ExpressionTreeNode tan = new Tan(new Y());
		ExpressionTreeNode abs = new Abs(new Y());
		ExpressionTreeNode sin = new Sin(new Y());
		
		assertEquals(atan, atan);
		assertEquals(atanSame, atan);
		assertNotEquals(atan, atanDifferent);
		assertNotEquals(atanSame, atanDifferent);
		assertNotEquals(atan, tan);
		assertNotEquals(atan, abs);
		assertNotEquals(atan, sin);
		
	}
	
	@Test
	public void testTokenizeBasicFunctionExpression() {
		String expression = "atan(x)";
		List<Token> tokens = tokenizer.parseTokens(expression);
		assertEquals(new AtanToken(), tokens.get(0));
		assertEquals(new LeftParenToken(), tokens.get(1));
		assertEquals(new IdentifierToken("x"), tokens.get(2));
		assertEquals(new RightParenToken(), tokens.get(3));
	}

}
