package tests;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import picasso.parser.ExpressionTreeGenerator;
import picasso.parser.Tokenizer;
import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Exp;
import picasso.parser.language.expressions.Log;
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
import picasso.parser.tokens.functions.LogToken;

/**
 * Unit tests for the log function
 * @author Leon Hoang
 */
class LogTests {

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
	public void testExpEvaluation() {
		Log myTree = new Log(new X());
		
		// some straightforward tests
		assertEquals(new RGBColor(0, 0, 0), myTree.evaluate(1, -1)); // log(1) = 0
		double log2 = Math.log(2);
		assertEquals(new RGBColor(log2, log2, log2), myTree.evaluate(2, .5));
		double logE = Math.log(Math.E);
		assertEquals(new RGBColor(logE, logE, logE), myTree.evaluate(Math.E, -1));
		
		// test negative values
		double logNeg1 = Math.log(Math.abs(-1));
		assertEquals(new RGBColor(logNeg1, logNeg1, logNeg1), myTree.evaluate(-1, 0)); // log(|-1|) = log(1) = 0
		double logNeg2 = Math.log(Math.abs(-2));
		assertEquals(new RGBColor(logNeg2, logNeg2, logNeg2), myTree.evaluate(-2, .5)); // log(|-2|) = log(2)
		
		// test several values 
		double[] tests = {-10, -2, -1, -0.1, 0.1, 0.5, 1, 2, Math.E, 10};
		for (double testVal : tests) {
			double logTestVal = Math.log(Math.abs(testVal));
			assertEquals(new RGBColor(logTestVal, logTestVal, logTestVal),
					myTree.evaluate(testVal, -.7));
			assertEquals(new RGBColor(logTestVal, logTestVal, logTestVal),
					myTree.evaluate(testVal, testVal));	
		}
	}
	
	@Test
	public void logFunctionTests() {
		ExpressionTreeNode e = parser.makeExpression("log(x)");
		assertEquals(new Log(new X()), e);
		
		e = parser.makeExpression("log(y)");
		assertEquals(new Log(new Y()), e);
		
		e = parser.makeExpression("log(x + y)");
		assertEquals(new Log(new Addition(new X(), new Y())), e);
	}
	
	@Test
	public void testToString() {
		ExpressionTreeNode logY = new Log(new Y());
		assertEquals("Log(y)", logY.toString());
		
		ExpressionTreeNode logX = new Log(new X());
		assertEquals("Log(x)", logX.toString());
	}
	
	@Test
	public void testEquals() {
		ExpressionTreeNode log = new Log(new Y());
		ExpressionTreeNode logSame = new Log(new Y());
		ExpressionTreeNode logDifferent = new Log(new X());
		ExpressionTreeNode tan = new Tan(new Y());
		ExpressionTreeNode abs = new Abs(new Y());
		ExpressionTreeNode sin = new Sin(new Y());
		ExpressionTreeNode exp = new Exp(new Y());
		
		assertEquals(log, log);
		assertEquals(logSame, log);
		assertNotEquals(log, logDifferent);
		assertNotEquals(logSame, logDifferent);
		assertNotEquals(log, tan);
		assertNotEquals(log, abs);
		assertNotEquals(log, sin);
		assertNotEquals(log, exp);
	}
	
	@Test
	public void testTokenizeBasicFunctionExpression() {
		String expression = "log(x)";
		List<Token> tokens = tokenizer.parseTokens(expression);
		assertEquals(new LogToken(), tokens.get(0));
		assertEquals(new LeftParenToken(), tokens.get(1));
		assertEquals(new IdentifierToken("x"), tokens.get(2));
		assertEquals(new RightParenToken(), tokens.get(3));
	}

}
