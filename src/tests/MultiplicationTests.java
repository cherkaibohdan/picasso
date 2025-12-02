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
import picasso.parser.language.expressions.Multiplication;//use mult instead
import picasso.parser.language.expressions.RGBColor;
import picasso.parser.language.expressions.Sin;
import picasso.parser.language.expressions.X;
import picasso.parser.language.expressions.Y;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.operations.StarToken;

import picasso.parser.tokens.chars.LeftParenToken;
import picasso.parser.tokens.chars.RightParenToken;

import picasso.parser.tokens.functions.FloorToken;
import picasso.parser.tokens.operations.PlusToken;

/**
 * This organization doesn't take advantage of the @BeforeEach set up step, but
 * it may be easier to think about the tests this way. (Duplicates some tests
 * from the  JUnit Test Classes for addition)
 * 
 * @author Philip Kwan
 */
class MultiplicationTests {
	
	private static ExpressionTreeGenerator parser;
	private Tokenizer tokenizer;
//--=-preliminaries (same as addition)
	@BeforeAll 
	static void setUpBeforeEachClass() throws Exception {
		parser = new ExpressionTreeGenerator(); 
	}
	@BeforeEach
	public void setUp() throws Exception {
		tokenizer = new Tokenizer();
	}
//----------------------------meat&potatoes
	
	//evaluationtest similar to addition
	@Test 
    public void testMultiplicationEvaluation() {
        Multiplication myTree = new Multiplication(new X(), new Y());

        assertEquals(new RGBColor(0,0,0), myTree.evaluate(0,0)); //0 *0 = 0
        assertEquals(new RGBColor(0.5,0.5,0.5), myTree.evaluate(0.5,1)); //0.5 * 1 = 0.5
        assertEquals(new RGBColor(-1,-1,-1), myTree.evaluate(-1,1));    //-1*1 = -1
        assertEquals(new RGBColor(-0.2, -0.2, -0.2), myTree.evaluate(-0.5, 0.4)); //fractions
        assertEquals(new RGBColor(0.35, 0.35, 0.35), myTree.evaluate(0.7, 0.5));
    }
	@Test
	public void testMultiplicationToString() {
		ExpressionTreeNode multiplication = new Multiplication(new X(), new Y());
		assertEquals("Multiplication(x, y)", multiplication.toString());
	}
	
	@Test
    public void testMultiplicationEvaluationWithTwoX() {
        Multiplication myTreeOfTwoX = new Multiplication(new X(), new X());
        assertEquals(new RGBColor(0.25, 0.25, 0.25), myTreeOfTwoX.evaluate(0.5, -0.3));
    }	
    @Test //practically the same as addition
    public void testCompositeFunctions() {
        Multiplication myTree = new Multiplication(new Sin(new X()), new Sin(new Y()));
        double[][] testValues = {{0, 0},{Math.PI / 2, Math.PI / 2},{-Math.PI / 3, Math.PI / 4}};
        for (double[] values : testValues) {
            double e = Math.sin(values[0]) * Math.sin(values[1]);
            assertEquals(new RGBColor(e, e, e), myTree.evaluate(values[0], values[1]));
        }
    }
	
	@Test
	public void testCommutativeMultiplication() {
		Multiplication myTree = new Multiplication(new X(), new Y());
		double[][] testValues = {{0.3, 0.4}, {-0.7, 0.5}, {1, 0}};
		for (double[] values : testValues) {
			assertEquals(myTree.evaluate(values[0], values[1]), myTree.evaluate(values[1], values[0]));
		}
	}
	
	@Test
	public void testEqualsMultiplication() {
		Multiplication myTree = new Multiplication(new X(), new Y());
		Multiplication switchMyTree = new Multiplication(new Y(), new X());
		Multiplication sameMyTree = new Multiplication(new X(), new Y());
		Multiplication differentMyTree = new Multiplication(new X(), new X());
		assertEquals(myTree, myTree);
		assertNotEquals(myTree, switchMyTree);
		assertEquals(myTree, sameMyTree);
		assertNotEquals(myTree, differentMyTree);
		assertNotEquals(differentMyTree, sameMyTree);
	}
	
	@Test
	public void testParseMultiplication() {
		String stringExpression = "x*y";
		List<Token> tokens = tokenizer.parseTokens(stringExpression);
		
		assertEquals(new IdentifierToken("x"), tokens.get(0));
		assertEquals(new StarToken(), tokens.get(1));
		assertEquals(new IdentifierToken("y"), tokens.get(2));
	}
	
}