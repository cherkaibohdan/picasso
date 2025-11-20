package tests;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import picasso.parser.ExpressionTreeGenerator;
import picasso.parser.Tokenizer;
import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Sin;
import picasso.parser.language.expressions.Cos;
import picasso.parser.language.expressions.Abs;
import picasso.parser.language.expressions.Addition;
import picasso.parser.language.expressions.RGBColor;
import picasso.parser.language.expressions.X;
import picasso.parser.language.expressions.Y;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.chars.LeftParenToken;
import picasso.parser.tokens.chars.RightParenToken;
import picasso.parser.tokens.functions.SinToken;

/**
 * Sin tests
 * 
 * @author Leon Hoang
 */
class SinTests {
	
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
	public void testSinEvaluation() {
		Sin myTree = new Sin(new X());
		
		// some straightforward tests
		assertEquals(new RGBColor(0, 0, 0), myTree.evaluate(0, -1)); // sin(0) = 0
		double sin1 = Math.sin(1);
		assertEquals(new RGBColor(sin1, sin1, sin1), myTree.evaluate(1, .5));
		double sinNeg1 = Math.sin(-1);
		assertEquals(new RGBColor(sinNeg1, sinNeg1, sinNeg1), myTree.evaluate(-1, -1));
		
		// test several values 
		double[] tests = {-1, -.5, 0, .5, 1, Math.PI / 2, Math.PI};
		for (double testVal : tests) {
			double sinOfTestVal = Math.sin(testVal);
			assertEquals(new RGBColor(sinOfTestVal, sinOfTestVal, sinOfTestVal),
					myTree.evaluate(testVal, -.7));
			assertEquals(new RGBColor(sinOfTestVal, sinOfTestVal, sinOfTestVal),
					myTree.evaluate(testVal, testVal));	
		}
	}
	
	@Test
	public void sinFunctionTests() {
		ExpressionTreeNode e = parser.makeExpression("sin(x)");
		assertEquals(new Sin(new X()), e);
		
		e = parser.makeExpression("sin(y)");
		assertEquals(new Sin(new Y()), e);
		
		e = parser.makeExpression("sin(x + y)");
		assertEquals(new Sin(new Addition(new X(), new Y())), e);
	}
	
	@Test
	public void testToString() {
		ExpressionTreeNode sinY = new Sin(new Y());
		assertEquals("Sin(y)", sinY.toString());
		
		ExpressionTreeNode sinX = new Sin(new X());
		assertEquals("Sin(x)", sinX.toString());
	}
	
	@Test
	public void testEquals() {
		ExpressionTreeNode sin = new Sin(new Y());
		ExpressionTreeNode sinSame = new Sin(new Y());
		ExpressionTreeNode sinDifferent = new Sin(new X());
		ExpressionTreeNode cos = new Cos(new Y());
		ExpressionTreeNode abs = new Abs(new Y());
		
		assertEquals(sin, sin);
		assertEquals(sinSame, sin);
		assertNotEquals(sin, sinDifferent);
		assertNotEquals(sinSame, sinDifferent);
		assertNotEquals(sin, cos);
		assertNotEquals(sin, abs);
		
	}
	
	@Test
	public void testTokenizeBasicFunctionExpression() {
		String expression = "sin(x)";
		List<Token> tokens = tokenizer.parseTokens(expression);
		assertEquals(new SinToken(), tokens.get(0));
		assertEquals(new LeftParenToken(), tokens.get(1));
		assertEquals(new IdentifierToken("x"), tokens.get(2));
		assertEquals(new RightParenToken(), tokens.get(3));
	}

}
