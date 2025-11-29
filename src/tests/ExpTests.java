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
import picasso.parser.tokens.functions.ExpToken;

/**
 * 
 * @author Leon Hoang
 */
class ExpTests {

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
		Exp myTree = new Exp(new X());
		
		// some straightforward tests
		assertEquals(new RGBColor(1, 1, 1), myTree.evaluate(0, -1)); // exp(0) = 1
		double exp1 = Math.exp(1);
		assertEquals(new RGBColor(exp1, exp1, exp1), myTree.evaluate(1, .5));
		double expNeg1 = Math.exp(-1);
		assertEquals(new RGBColor(expNeg1, expNeg1, expNeg1), myTree.evaluate(-1, -1));
		
		// test several values 
		double[] tests = {-1, -.5, 0, .5, 1, Math.PI / 2, Math.PI};
		for (double testVal : tests) {
			double expOfTestVal = Math.exp(testVal);
			assertEquals(new RGBColor(expOfTestVal, expOfTestVal, expOfTestVal),
					myTree.evaluate(testVal, -.7));
			assertEquals(new RGBColor(expOfTestVal, expOfTestVal, expOfTestVal),
					myTree.evaluate(testVal, testVal));	
		}
	}
	
	@Test
	public void expFunctionTests() {
		ExpressionTreeNode e = parser.makeExpression("exp(x)");
		assertEquals(new Exp(new X()), e);
		
		e = parser.makeExpression("exp(y)");
		assertEquals(new Exp(new Y()), e);
		
		e = parser.makeExpression("exp(x + y)");
		assertEquals(new Exp(new Addition(new X(), new Y())), e);
	}
	
	@Test
	public void testToString() {
		ExpressionTreeNode expY = new Exp(new Y());
		assertEquals("Exp(y)", expY.toString());
		
		ExpressionTreeNode expX = new Exp(new X());
		assertEquals("Exp(x)", expX.toString());
	}
	
	@Test
	public void testEquals() {
		ExpressionTreeNode exp = new Exp(new Y());
		ExpressionTreeNode expSame = new Exp(new Y());
		ExpressionTreeNode expDifferent = new Exp(new X());
		ExpressionTreeNode tan = new Tan(new Y());
		ExpressionTreeNode abs = new Abs(new Y());
		ExpressionTreeNode sin = new Sin(new Y());
		
		assertEquals(exp, exp);
		assertEquals(expSame, exp);
		assertNotEquals(exp, expDifferent);
		assertNotEquals(expSame, expDifferent);
		assertNotEquals(exp, tan);
		assertNotEquals(exp, abs);
		assertNotEquals(exp, sin);
		
	}
	
	@Test
	public void testTokenizeBasicFunctionExpression() {
		String expression = "exp(x)";
		List<Token> tokens = tokenizer.parseTokens(expression);
		assertEquals(new ExpToken(), tokens.get(0));
		assertEquals(new LeftParenToken(), tokens.get(1));
		assertEquals(new IdentifierToken("x"), tokens.get(2));
		assertEquals(new RightParenToken(), tokens.get(3));
	}

}
