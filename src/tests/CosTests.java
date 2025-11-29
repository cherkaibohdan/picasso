package tests;

import static org.junit.jupiter.api.Assertions.*; //copied from floorTests!

import java.util.List;

//import java.util.List;redundant yellow lines

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import picasso.parser.ExpressionTreeGenerator;
//import picasso.parser.SemanticAnalyzer;redundant yellow lines
import picasso.parser.Tokenizer;
//import picasso.parser.language.ExpressionTreeNode;redundant yellow lines
//import picasso.parser.language.expressions.Floor; redundant yellow lines
import picasso.parser.language.expressions.RGBColor;
import picasso.parser.language.expressions.Sin;
import picasso.parser.language.expressions.X;
import picasso.parser.language.expressions.Y;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.chars.LeftParenToken;
import picasso.parser.tokens.chars.RightParenToken;
import picasso.parser.tokens.functions.SinToken;
import picasso.parser.tokens.functions.CosToken;
import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Abs;
import picasso.parser.language.expressions.Cos; //needed to test cost
import picasso.parser.language.expressions.Floor;

/**
 * Tested Cos functions
 * 
 * @author Philip Kwan
 */
class CosTests {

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
    //All above is copied from FloorTests
    
    
    //Tests specific to Cosine:
    @Test
    public void testCosEvaluation() { //evaluate similar to the floor
        Cos myTree = new Cos(new X()); //create instance of cos expression tree node for testing 
        
        assertEquals(new RGBColor(1,1, 1), myTree.evaluate(0, 0)); //cos(0) = 1
        assertEquals(new RGBColor(-1, -1,-1), myTree.evaluate(Math.PI, 0));//cos(pi)=-1
        assertEquals(new RGBColor(Math.cos(-1), Math.cos(-1), Math.cos(-1)), myTree.evaluate(-1, 0)); //test negative input
        assertEquals(new RGBColor(Math.cos(0.5), Math.cos(0.5), Math.cos(0.5)), myTree.evaluate(0.5, 0)); //testing decimal input via 0.5
        
        
    }
    //make sure sin doesn't equal cosine. 
	@Test
	public void testEquals() {
		ExpressionTreeNode cos = new Cos(new Y());
		ExpressionTreeNode cosSame = new Cos(new Y());
		ExpressionTreeNode cosDifferent = new Cos(new X());
		ExpressionTreeNode Sin = new Sin(new Y());
		ExpressionTreeNode abs = new Abs(new Y());
		
		assertEquals(cos, cos);
		assertEquals(cosSame, cos);
		assertNotEquals(cos, cosDifferent);
		assertNotEquals(cosSame, cosDifferent);
		assertNotEquals(cos, Sin);
		assertNotEquals(cos, abs);
		
	}
	
	@Test
	public void testTokenizeBasicFunctionExpression() {
		String expression = "cos(x)";
		List<Token> tokens = tokenizer.parseTokens(expression);
		assertEquals(new CosToken(), tokens.get(0));
		assertEquals(new LeftParenToken(), tokens.get(1));
		assertEquals(new IdentifierToken("x"), tokens.get(2));
		assertEquals(new RightParenToken(), tokens.get(3));
	}

    /**
     * checking whether the picasso parser can interpret the cosine and build its expressino tree
     */
    @Test
    public void testCosParsing() {
        var tree = parser.makeExpression("cos(x)"); //make the expression that the user would type for cos and put it into an expression tree
        //evaluate the expression tree at our selected point 0,0 and assess whether the parsed expression works correctly.
        RGBColor result = tree.evaluate(0, 0); 
        assertEquals(new RGBColor(1, 1, 1), result);
    }
}
