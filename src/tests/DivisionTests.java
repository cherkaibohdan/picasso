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
import picasso.parser.language.expressions.Division;
import picasso.parser.language.expressions.Floor;
import picasso.parser.language.expressions.RGBColor;
import picasso.parser.language.expressions.Sin;
import picasso.parser.language.expressions.X;
import picasso.parser.language.expressions.Y;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.operations.SlashToken;

/**
 * This organization doesn't take advantage of the @BeforeEach set up step, but
 * it may be easier to think about the tests this way. (Duplicates some tests
 * from the  JUnit Test Classes for addition)
 * 
 * @author Bohdan Cherkai
 */
class DivisionTests {
	
	private static ExpressionTreeGenerator parser;
	private Tokenizer tokenizer;
//--=-preliminaries (same as multiplication)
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
        Division myTree = new Division(new X(), new Y());
        assertEquals(new RGBColor(0.5,0.5,0.5), myTree.evaluate(0.5,1)); //0.5 / 1 = 0.5
        assertEquals(new RGBColor(-1,-1,-1), myTree.evaluate(-1,1));    //-1/1 = -1
        assertEquals(new RGBColor(-1.25, -1.25, -1.25), myTree.evaluate(-0.5, 0.4)); //fractions
        assertEquals(new RGBColor(1.4, 1.4, 1.4), myTree.evaluate(0.7, 0.5));
        assertEquals(new RGBColor(0.4, 0.4, 0.4), myTree.evaluate(0.8, 2)); //fractions
    }
	@Test
	public void testDivisionToString() {
		ExpressionTreeNode division = new Division(new X(), new Y());
		assertEquals("Division(x, y)", division.toString());
	}
	
	@Test
    public void testDivisionEvaluationWithTwoX() {
        Division myTreeOfTwoX = new Division(new X(), new X());
        assertEquals(new RGBColor(1, 1, 1), myTreeOfTwoX.evaluate(0.5, -0.3));
    }	
    @Test //practically the same as multiplication
    public void testCompositeFunctions() {
        Division myTree = new Division(new Sin(new X()), new Sin(new Y()));
        double[][] testValues = {{Math.PI / 2, Math.PI / 2},{-Math.PI / 3, Math.PI / 4}};
        for (double[] values : testValues) {
            double e = Math.sin(values[0]) / Math.sin(values[1]);
            assertEquals(new RGBColor(e, e, e), myTree.evaluate(values[0], values[1]));
        }
    }
	
	@Test
	public void testEqualsDivision() {
		Division myTree = new Division(new X(), new Y());
		Division switchMyTree = new Division(new Y(), new X());
		Division sameMyTree = new Division(new X(), new Y());
		Division differentMyTree = new Division(new X(), new X());
		assertEquals(myTree, myTree);
		assertNotEquals(myTree, switchMyTree);
		assertEquals(myTree, sameMyTree);
		assertNotEquals(myTree, differentMyTree);
		assertNotEquals(differentMyTree, sameMyTree);
	}
	
	@Test
	public void testsDivisionByZero() {
        Division myTree = new Division(new X(), new Y());
        assertEquals(new RGBColor(0,0,0), myTree.evaluate(0,0)); //0 / 0 = 0
        assertEquals(new RGBColor(0,0,0), myTree.evaluate(1,0)); //1 / 0 = 0
	}
	
	@Test
	public void testParseDivision() {
		String stringExpression = "x/y";
		List<Token> tokens = tokenizer.parseTokens(stringExpression);
		
		assertEquals(new IdentifierToken("x"), tokens.get(0));
		assertEquals(new SlashToken(), tokens.get(1));
		assertEquals(new IdentifierToken("y"), tokens.get(2));
		
		ExpressionTreeNode e = parser.makeExpression("x/y");
		assertEquals(new Division(new X(), new Y()), e);
	}
	
}