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
import picasso.parser.language.expressions.Floor;
import picasso.parser.language.expressions.Addition;
import picasso.parser.language.expressions.RGBColor;
import picasso.parser.language.expressions.Sin;
import picasso.parser.language.expressions.X;
import picasso.parser.language.expressions.Y;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.chars.LeftParenToken;
import picasso.parser.tokens.chars.RightParenToken;
import picasso.parser.tokens.functions.FloorToken;
import picasso.parser.tokens.operations.PlusToken;

/**
 * This organization doesn't take advantage of the @BeforeEach set up step, but
 * it may be easier to think about the tests this way. (Duplicates some tests
 * from other JUnit Test Classes.)
 * 
 * @author Bohdan Cherkai
 */
class AdditionTests {
	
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
	public void testAdditionEvaluation() {
		Addition myTree = new Addition(new X(), new Y());
		assertEquals(new RGBColor(0, 0, 0), myTree.evaluate(0, 0)); //tests 0+
		assertEquals(new RGBColor(1, 1, 1), myTree.evaluate(0, 1)); //
		assertEquals(new RGBColor(1, 1, 1), myTree.evaluate(1, 0));
		assertEquals(new RGBColor(0.9, 0.9, 0.9), myTree.evaluate(0.4, 0.5)); //
		assertEquals(new RGBColor(-0.5, -0.5, -0.5), myTree.evaluate(-1, 0.5));
		assertEquals(new RGBColor(-0.9, -0.9, -0.9), myTree.evaluate(-0.5, -0.4));
		//assertEquals(new RGBColor(2, 2, 2), myTree.evaluate(1, 1)); //clamping
		//assertEquals(new RGBColor(-2, -2, -2), myTree.evaluate(-1, -1)); //clamping
		
	}
	@Test
	public void testAdditionToString() {
		ExpressionTreeNode addition = new Addition(new X(), new Y());
		assertEquals("Addition(x, y)", addition.toString());
	}
	
	@Test
	public void testAdditionEvaluationWithTwoX() {
		Addition myTreeOfTwoX = new Addition(new X(), new X());
		assertEquals(new RGBColor(1, 1, 1), myTreeOfTwoX.evaluate(0.5, 0.2));
	}
	
	@Test
	public void testCompositeFunctions() {
		Addition myTree = new Addition(new Sin(new X()), new Sin(new Y()));
		double[][] testValues = {{0, 0}, {Math.PI/2, Math.PI/2}, {-Math.PI/2, Math.PI/4}};
		for (double[] values : testValues) {
			double e = Math.sin(values[0]) + Math.sin(values[1]);
			assertEquals(new RGBColor(e, e, e), myTree.evaluate(values[0], values[1]));
		}
	}
	
	@Test
	public void testCommutativeAddition() {
		Addition myTree = new Addition(new X(), new Y());
		double[][] testValues = {{0.3, 0.4}, {-0.7, 0.5}, {1, 0}};
		for (double[] values : testValues) {
			assertEquals(myTree.evaluate(values[0], values[1]), myTree.evaluate(values[1], values[0]));
		}

	}
	
	@Test
	public void testEqualsAddition() {
		Addition myTree = new Addition(new X(), new Y());
		Addition switchMyTree = new Addition(new Y(), new X());
		Addition sameMyTree = new Addition(new X(), new Y());
		Addition differentMyTree = new Addition(new X(), new X());
		assertEquals(myTree, myTree);
		assertNotEquals(myTree, switchMyTree);
		assertEquals(myTree, sameMyTree);
		assertNotEquals(myTree, differentMyTree);
		assertNotEquals(differentMyTree, sameMyTree);
	}
	
	@Test
	public void testParseAddition() {
		String stringExpression = "x+y";
		List<Token> tokens = tokenizer.parseTokens(stringExpression);
		assertEquals(new IdentifierToken("x"), tokens.get(0));
		assertEquals(new PlusToken(), tokens.get(1));
		assertEquals(new IdentifierToken("y"), tokens.get(2));
	}
	
}