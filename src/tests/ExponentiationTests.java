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
import picasso.parser.language.expressions.Constant;
import picasso.parser.language.expressions.Exponentiation;//use exponentiation instead
import picasso.parser.language.expressions.RGBColor;
import picasso.parser.language.expressions.Sin;
import picasso.parser.language.expressions.X;
import picasso.parser.language.expressions.Y;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.operations.CaretToken;

/**
 * This organization doesn't take advantage of the @BeforeEach set up step, but
 * it may be easier to think about the tests this way. (Duplicates some tests
 * from the  JUnit Test Classes for addition)
 * 
 * @author Philip Kwan
 */
class ExponentiationTests {
	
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
	
	//evaluationtest similar to multiplication
	@Test 
    public void testExponentiationEvaluation() {
        Exponentiation myTree = new Exponentiation(new X(), new Y());

        assertEquals(new RGBColor(1,1,1), myTree.evaluate(0,0)); //0 ^0 = 1
        assertEquals(new RGBColor(0.5,0.5,0.5), myTree.evaluate(0.5,1)); //0.5 ^ 1 = 0.5
        assertEquals(new RGBColor(1,1,1), myTree.evaluate(-1,2));    //-1^2 = 1
        assertEquals(new RGBColor(0.71, 0.71, 0.71), myTree.evaluate(0.5, 0.5)); //1/2^1/2
    }
	@Test
	public void testExponentiationToString() {
		ExpressionTreeNode Exponentiation = new Exponentiation(new X(), new Y());
		assertEquals("Exponentiation(x, y)", Exponentiation.toString());
	}
	
	@Test 
    public void testExponentiationEvaluationWithTwoX() {
		Exponentiation myTreeOfTwoX = new Exponentiation(new X(), new X());//eval for x^x
	    double x = 0.5;
	    double expectedVal = Math.pow(x, x);  //0.71
	    
	    RGBColor expected = new RGBColor(expectedVal, expectedVal, expectedVal);
	    assertEquals(expected, myTreeOfTwoX.evaluate(x, 1));  //any y works
 }	
	
    @Test // review this 
    public void testCompositeFunctions() {
        Exponentiation myTree = new Exponentiation(new Addition(new Sin(new X()), new Constant(1)), new Sin(new Y()));
        double[][] testValues = {{0, 0},{Math.PI / 2, Math.PI / 2},{-Math.PI / 3, Math.PI / 4}};
        for (double[] values : testValues) {
	        double base = Math.sin(values[0])+1;//set base to be the first value in the pair
	        double exp  = Math.sin(values[1]);//set power to be the second value in the pair
	        double expected = Math.pow(base, exp);
	        assertEquals(new RGBColor(expected, expected, expected),myTree.evaluate(values[0], values[1]));
        }
    }
    
	//exponentiation is actually not equal so we had to change to assertNotequal
	@Test
    public void testNonCommutativityOfExponentiation() {
        Exponentiation myTree = new Exponentiation(new X(), new Y());
        double a = myTree.evaluate(1, 2).getRed();
        double b = myTree.evaluate(2, 1).getRed();

        assertNotEquals(a, b);
    }
	
	@Test
	public void testEqualsExponentiation() {
		Exponentiation myTree = new Exponentiation(new X(), new Y());
		Exponentiation switchMyTree = new Exponentiation(new Y(), new X());
		Exponentiation sameMyTree = new Exponentiation(new X(), new Y());
		Exponentiation differentMyTree = new Exponentiation(new X(), new X());
		assertEquals(myTree, myTree);
		assertNotEquals(myTree, switchMyTree);
		assertEquals(myTree, sameMyTree);
		assertNotEquals(myTree, differentMyTree);
		assertNotEquals(differentMyTree, sameMyTree);
	}
	
	@Test
	public void testParseExponentiation() {
		String stringExpression = "x^y";
		List<Token> tokens = tokenizer.parseTokens(stringExpression);
		
		assertEquals(new IdentifierToken("x"), tokens.get(0));
		assertEquals(new CaretToken(), tokens.get(1));
		assertEquals(new IdentifierToken("y"), tokens.get(2));
		
		ExpressionTreeNode expr = parser.makeExpression("x^y");
		assertEquals(new Exponentiation(new X(), new Y()), expr);
		
	}
	
}