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
import picasso.parser.language.expressions.Abs;
import picasso.parser.language.expressions.Addition;
import picasso.parser.language.expressions.Cos;
import picasso.parser.language.expressions.Floor;
import picasso.parser.language.expressions.RGBColor;
import picasso.parser.language.expressions.Sin;
import picasso.parser.language.expressions.Tan;
import picasso.parser.language.expressions.X;
import picasso.parser.language.expressions.Y;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.chars.LeftParenToken;
import picasso.parser.tokens.chars.RightParenToken;
import picasso.parser.tokens.functions.TanToken;

/**
 * Tan Tests
 * 
 * @author Bohdan Cherkai
 */
 class TanTests {
	 
	private static ExpressionTreeGenerator parser;
	private Tokenizer tokenizer;
	
	@BeforeAll
	static void setUpBeforeClass() throws Exception {
		parser = new ExpressionTreeGenerator();
	}
	
	@BeforeEach
	public void setUp() throws Exception {
		tokenizer = new Tokenizer();
	}
	
	@Test
	public void testTanEvaluation() {
		Tan myTree = new Tan(new X());
		
		//some straightforward tests
		assertEquals(new RGBColor(0, 0, 0), myTree.evaluate(0, 0)); //tan(0) = 0
		assertEquals(new RGBColor(1, 1, 1), myTree.evaluate(Math.PI/4, 0)); //tan(pi/4)=1
		assertEquals(new RGBColor(Math.tan(-1), Math.tan(-1), Math.tan(-1)), myTree.evaluate(-1, 0)); //test negative input
		assertEquals(new RGBColor(Math.tan(0.5), Math.tan(0.5), Math.tan(0.5)), myTree.evaluate(0.5, 0)); //testing decimal input
		
		double[] tests = {-1, -.5, 0, .5, 1, Math.PI / 2, Math.PI, Math.PI/4, -Math.PI/2, -Math.PI, -Math.PI/4}; //put in special tan 

		for (double testVal : tests) {
			double tanOfTestVal = Math.tan(testVal);
			assertEquals(new RGBColor(tanOfTestVal, tanOfTestVal, tanOfTestVal), myTree.evaluate(testVal, -1));
			assertEquals(new RGBColor(tanOfTestVal, tanOfTestVal, tanOfTestVal), myTree.evaluate(testVal, testVal));
		}
	}
	
	@Test
	public void tanFunctionTests() {
		ExpressionTreeNode e = parser.makeExpression("tan(x)");
		assertEquals(new Tan(new X()), e);
		
		e = parser.makeExpression("tan(y)");
		assertEquals(new Tan(new Y()), e);
		
		e = parser.makeExpression("tan(x+y)");
		assertEquals(new Tan(new Addition(new X(), new Y())), e);
	}
	
	@Test
	public void testToString() {
		ExpressionTreeNode tanY = new Tan(new Y());
		assertEquals("Tan(y)", tanY.toString());
		
		ExpressionTreeNode tanX = new Tan(new X());
		assertEquals("Tan(x)", tanX.toString());

	}
	
	@Test
	public void testEquals() {
		ExpressionTreeNode tan = new Tan(new Y());
		ExpressionTreeNode tanSame = new Tan(new Y());
		ExpressionTreeNode tanDifferent = new Tan(new X());
		ExpressionTreeNode cos = new Cos(new Y());
		ExpressionTreeNode abs = new Abs(new Y());
		ExpressionTreeNode sin = new Sin(new Y());
		ExpressionTreeNode floor = new Floor(new Y());
		
		assertEquals(tan, tan);
		assertEquals(tanSame, tan);
		assertNotEquals(tan, tanDifferent);
		assertNotEquals(tanSame, tanDifferent);
		assertNotEquals(tan, cos);
		assertNotEquals(tan, abs);
		assertNotEquals(tan, sin);
		assertNotEquals(tan, floor);
	}
	
	@Test
	public void testTokenizeBasicFunctionExpression() {
		String expression = "tan(x)";
		List<Token> tokens = tokenizer.parseTokens(expression);
		assertEquals(new TanToken(), tokens.get(0));
		assertEquals(new LeftParenToken(), tokens.get(1));
		assertEquals(new IdentifierToken("x"), tokens.get(2));
		assertEquals(new RightParenToken(), tokens.get(3));
	}

	
}
