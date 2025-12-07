package tests;

import static org.junit.Assert.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import java.util.Stack;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import picasso.parser.AssignmentAnalyzer;
import picasso.parser.ExpressionTreeGenerator;
import picasso.parser.IdentifierAnalyzer;
import picasso.parser.ParseException;
import picasso.parser.SemanticAnalyzer;
import picasso.parser.Tokenizer;
import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Addition;
import picasso.parser.language.expressions.Constant;
import picasso.parser.language.expressions.X;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.NumberToken;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.operations.AssignmentToken;
import picasso.parser.tokens.operations.PlusToken;

public class AssignmentAnalyzerTests {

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
	
	@BeforeEach
	public void clearTheVariables() {
		IdentifierAnalyzer.clearTheVariables();
	}

//	@Test 
//	public void testSimpleAssignments() {
//		
//		assertEquals(new RGBColor(0, 0, 0), //identifier)
//	}
//	// a = 0
//	
//	
//	
//	// a = sin(x)
//	
//	//a = -1
//	
//	//b = a

	// tests tokenization
	@Test
	public void testTokenizationAssignment() {
		String stringExpression = "a=0";
		List<Token> tokens = tokenizer.parseTokens(stringExpression);
		assertEquals(new IdentifierToken("a"), tokens.get(0));
		assertEquals(new AssignmentToken(), tokens.get(1));
		assertEquals(new NumberToken(0), tokens.get(2));
	}

	// tests parsing
	@Test
	public void testParsingAssignment() {
		Stack<Token> testedTokens = new Stack<>();
		testedTokens.push(new IdentifierToken("a"));
		testedTokens.push(new NumberToken(0));
		testedTokens.push(new AssignmentToken());

		ExpressionTreeNode expr = SemanticAnalyzer.getInstance().generateExpressionTree(testedTokens);
		ExpressionTreeNode result = expr;
		ExpressionTreeNode expected = new Constant(0);
		assertEquals(expected, result);
	}

	// does the expr get stored in the map?
	@Test
	public void testStoringInTheMap() {

		// creates a stack for the test
		Stack<Token> testedTokens = new Stack<>();
		testedTokens.push(new IdentifierToken("a"));
		testedTokens.push(new NumberToken(0));
		testedTokens.push(new AssignmentToken());

		// creates an AssignmentAnalyzer object
		AssignmentAnalyzer idAnalyzer = new AssignmentAnalyzer();
		idAnalyzer.generateExpressionTree(testedTokens);
		// asserts that the key/value here equals the key/value in the map
		ExpressionTreeNode expected = new Constant(0);
		ExpressionTreeNode result = IdentifierAnalyzer.getMapExpressionTreeNode("a");
		assertEquals(expected, result);
		// assertEquals()
	}

	// does the expr get painted?

	@Test
	public void testMapGetter() {
		ExpressionTreeNode expected = new Constant(1);
		IdentifierAnalyzer.setMapExpressionTreeNode("okpa", new Constant(1));
		ExpressionTreeNode result = IdentifierAnalyzer.getMapExpressionTreeNode("okpa");
		assertEquals(expected, result);
	}
	
	//TEST: if a = 0, b = a, does it get properly reassigned?
	
	//TEST: a = 0, but then they pass in "a"
	@Test
	public void testWhenTheyPassInADefinedVariable() {
		 
	}
	
	
	//Test ExpressionTreeNode makeExpression
	
	
	//tests a simple case
	@Test
	public void superSimpleTest() {
		String testInput = "a = 1 + x";
		ExpressionTreeNode result = parser.makeExpression(testInput);
		ExpressionTreeNode expected = parser.makeExpression("1 + x");
		assertEquals(result, expected);	
	}
	
	
	//tests when no variable has been passed in
	@Test
	public void testNoVariableInput() {
		String testInput = "= 0.5 + y";		
		
		
		
		try {
		    parser.makeExpression(testInput);
		} catch (Exception e) {
			System.out.println();
		    System.out.println("The error message from the no var tests is " + e.getMessage());  
			System.out.println();

		}

		
		
		
		assertThrows(ParseException.class, () -> {
				parser.makeExpression(testInput);
			});
	}
	
	//tests when "==" is passed in
	@Test
	public void testTwoEquals() {
		String testInput = "==";		
		
		
		
		try {
		    parser.makeExpression(testInput);
		} catch (Exception e) {
			System.out.println();
		    System.out.println("The error message from the testTwoEquals " + e.getMessage());  
			System.out.println();

		}

		
		
		
		assertThrows(ParseException.class, () -> {
				parser.makeExpression(testInput);
			});
	}
	
	//tests when no expression is passed in
	@Test
	public void testNoExpression() {
		String testInput = "a = ";		
		
		
		
		try {
		    parser.makeExpression(testInput);
		} catch (Exception e) {
			System.out.println();
		    System.out.println("The error message from the testNoExpression " + e.getMessage());  //wrong test message!!!!!!
			System.out.println();

		}

		
		
		
		assertThrows(ParseException.class, () -> {
				parser.makeExpression(testInput);
			});
	}
	
	
	//tests composite assignments
	@Test
	public void testComposite() {
		String testInput = "a = sin(1 + x)";
		ExpressionTreeNode result = parser.makeExpression(testInput);
		ExpressionTreeNode expected = parser.makeExpression("sin(1 + x)");
		assertEquals(result, expected);	
	}
	
	//test when a variable in the expression is undefined
	@Test
	public void testUndefined() {
		String testInput = "a = 1 + b";		
		
		
		
		try {
		    parser.makeExpression(testInput);
		} catch (Exception e) {
			System.out.println();
		    System.out.println("The error message from the testUndefined " + e.getMessage());  
			System.out.println();

		}

		
		
		
		assertThrows(ParseException.class, () -> {
				parser.makeExpression(testInput);
			});
	}
	

	//test reassignment
	@Test
	public void testReassignment() {
		String testInput = "a = 1 + x";
		parser.makeExpression(testInput);
		String testInputTwo = "b = a + 1";
		ExpressionTreeNode resultTwo = parser.makeExpression(testInputTwo);
		ExpressionTreeNode expected = parser.makeExpression("1 + x + 1");
		assertEquals(resultTwo, expected);	
	}
	
	//tests when x is passed in as a expression name
	@Test
	public void testWhenXIsTheName() {
		String testInput = "x = 1";		
		
		
		
		try {
		    parser.makeExpression(testInput);
		} catch (Exception e) {
			System.out.println();
		    System.out.println("The error message from the testWhenXIsTheName " + e.getMessage());  
			System.out.println();

		}

		
		
		
		assertThrows(ParseException.class, () -> {
				parser.makeExpression(testInput);
			});
	}
	
	
	
	
	
	
}
