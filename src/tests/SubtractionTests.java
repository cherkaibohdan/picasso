package tests;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import picasso.parser.ExpressionTreeGenerator;
import picasso.parser.Tokenizer;
import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Floor;
import picasso.parser.language.expressions.Abs;
import picasso.parser.language.expressions.Addition;
import picasso.parser.language.expressions.RGBColor;
import picasso.parser.language.expressions.Sin;
import picasso.parser.language.expressions.Subtraction;
import picasso.parser.language.expressions.X;
import picasso.parser.language.expressions.Y;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.chars.LeftParenToken;
import picasso.parser.tokens.chars.RightParenToken;
import picasso.parser.tokens.functions.AbsToken;
import picasso.parser.tokens.operations.MinusToken;

/**
 * This organization doesn't take advantage of the @BeforeEach set up step, but
 * it may be easier to think about the tests this way. (Duplicates some tests
 * from other JUnit Test Classes.)
 * 
 * @author Rihards Paradnieks
 */
class SubtractionTests {
	
	private static ExpressionTreeGenerator parser;
	private Tokenizer tokenizer;
	
	@BeforeAll 
	static void setUpBeforeEachClass() throws Exception {
		parser = new ExpressionTreeGenerator(); 
	}
	@BeforeEach
	public void setUp() throws Exception {
		tokenizer = new Tokenizer();
	}
	
	@Test
	public void subtractionFunctionTests() {
		ExpressionTreeNode e = parser.makeExpression("x-y");
		assertEquals(new Subtraction(new X(), new Y()), e);

		e = parser.makeExpression("abs(y)-abs(x)");
		assertEquals(new Subtraction(new Abs(new Y()), new Abs(new X())), e);
		
		e = parser.makeExpression("floor(sin(x+y)) - x");
		assertEquals(new Subtraction(new Floor(new Sin(new Addition(new X(), new Y()))), new X()), e);
	}
	
	@Test 
	public void testAdditionEvaluation() {
		Subtraction myTree = new Subtraction(new X(), new Y());
		assertEquals(new RGBColor(0, 0, 0), myTree.evaluate(0, 0)); //tests 0-0=0
		assertEquals(new RGBColor(-1, -1, -1), myTree.evaluate(0, 1)); // tests 0-1=-1
		assertEquals(new RGBColor(1, 1, 1), myTree.evaluate(1, 0)); // tests 1-0=1
		assertEquals(new RGBColor(-0.1, -0.1, -0.1), myTree.evaluate(0.4, 0.5)); // tests 0.4-0.5=-0.1
		assertEquals(new RGBColor(-0.8, -0.8, -0.8), myTree.evaluate(-0.35, 0.45)); // tests -0.35-0.45=-0.8
		assertEquals(new RGBColor(-0.1, -0.1, -0.1), myTree.evaluate(-0.5, -0.4)); //tests -0.5-(-0.4)=-0.1
		//assertEquals(new RGBColor(2, 2, 2), myTree.evaluate(1, 1)); //clamping
		//assertEquals(new RGBColor(-2, -2, -2), myTree.evaluate(-1, -1)); //clamping
		
	}
	@Test
	public void testSubtractionToString() {
		ExpressionTreeNode subtraction = new Subtraction(new X(), new Y());
		assertEquals("Subtraction(x, y)", subtraction.toString());
	}
	
	@Test
	public void testSubtractionEvaluationWithSameVar() {
		Subtraction subtractTwoX = new Subtraction(new X(), new X());
		assertEquals(new RGBColor(0, 0, 0), subtractTwoX.evaluate(0.5, 0.2));
		
		Subtraction subtractTwoY = new Subtraction(new Y(), new Y());
		assertEquals(new RGBColor(0, 0, 0), subtractTwoY.evaluate(0.5, 0.2));
	}
	
	@Test
	public void testSubtractionCompositeFunctions() {
		Subtraction myTree = new Subtraction(new Sin(new X()), new Abs(new Y()));
		double[][] testValues = {{0, 0}, {Math.PI/2, -1}, {-Math.PI/2, 0.0003}, {0, -Math.PI}};
		for (double[] values : testValues) {
			double e = Math.sin(values[0]) - Math.abs(values[1]);
			assertEquals(new RGBColor(e, e, e), myTree.evaluate(values[0], values[1]));
		}
	}
	
	@Test
	public void testEqualsSubtraction() {
		Subtraction sub = new Subtraction(new X(), new Y());
		Subtraction subSame = new Subtraction(new X(), new Y());
		Subtraction subDifferent = new Subtraction(new Y(), new X());
		ExpressionTreeNode addition = new Addition(new X(), new Y());
		ExpressionTreeNode sine = new Sin(new X());

		assertEquals(sub, sub);
		assertEquals(subSame, sub);

		assertNotEquals(sub, subDifferent);
		assertNotEquals(subDifferent, subSame);
		
		assertNotEquals(sub, addition);
		assertNotEquals(sub, sine);
	}
	
	@Test
	public void testParseSubtraction() {
		String stringExpression = "abs(x)-y";
		List<Token> tokens = tokenizer.parseTokens(stringExpression);
		
		assertEquals(new AbsToken(), tokens.get(0));
		assertEquals(new LeftParenToken(), tokens.get(1));
		assertEquals(new IdentifierToken("x"), tokens.get(2));
		assertEquals(new RightParenToken(), tokens.get(3));
		assertEquals(new MinusToken(), tokens.get(4));
		assertEquals(new IdentifierToken("y"), tokens.get(5));
	}
	
}