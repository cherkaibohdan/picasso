package tests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import picasso.parser.ExpressionTreeGenerator;
import picasso.parser.Tokenizer;
import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Modulo;
import picasso.parser.language.expressions.RGBColor;
import picasso.parser.language.expressions.Sin;
import picasso.parser.language.expressions.X;
import picasso.parser.language.expressions.Y;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.operations.ModToken;

/**
 * Unit tests for Modulo binary operator
 * 
 * @author Leon Hoang
 */
class ModuloTests {
	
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
	public void testModuloEvaluation() {
		Modulo myTree = new Modulo(new X(), new Y());
		
		// Test basic modulo operations
		assertEquals(new RGBColor(0, 0, 0), myTree.evaluate(1, 1)); // 1 % 1 = 0
		assertEquals(new RGBColor(0.5, 0.5, 0.5), myTree.evaluate(0.5, 1)); // 0.5 % 1 = 0.5
		assertEquals(new RGBColor(0.2, 0.2, 0.2), myTree.evaluate(0.7, 0.5)); // 0.7 % 0.5 = 0.2
		assertEquals(new RGBColor(0, 0, 0), myTree.evaluate(0, 0.7)); // 0 % 0.7 = 0
		
		// Test with negative values
		double result1 = -0.7 % 0.5;
		assertEquals(new RGBColor(result1, result1, result1), myTree.evaluate(-0.7, 0.5));
		
		double result2 = 0.8 % -0.7;
		assertEquals(new RGBColor(result2, result2, result2), myTree.evaluate(0.8, -0.7));
	}
	
	@Test
	public void testModuloToString() {
		ExpressionTreeNode modulo = new Modulo(new X(), new Y());
		assertEquals("Modulo(x, y)", modulo.toString());
	}
	
	@Test
	public void testModuloEvaluationWithTwoX() {
		Modulo myTreeOfTwoX = new Modulo(new X(), new X());
		assertEquals(new RGBColor(0, 0, 0), myTreeOfTwoX.evaluate(0.5, 0.2)); // x % x = 0
	}
	
	@Test
	public void testCompositeFunctions() {
		Modulo myTree = new Modulo(new Sin(new X()), new Sin(new Y()));
		double[][] testValues = {{0, Math.PI/2}, {Math.PI/2, Math.PI/4}, {-Math.PI/2, Math.PI/6}};
		
		for (double[] values : testValues) {
			double sinX = Math.sin(values[0]);
			double sinY = Math.sin(values[1]);
			double e = sinX % sinY;
			assertEquals(new RGBColor(e, e, e), myTree.evaluate(values[0], values[1]));
		}
	}
	
	@Test
	public void testModuloByZero() {
		Modulo myTree = new Modulo(new X(), new Y());
		
		// x % 0 = NaN
		RGBColor result = myTree.evaluate(1, 0);
		
		assertTrue(Double.isNaN(result.getRed()));
		assertTrue(Double.isNaN(result.getGreen()));
		assertTrue(Double.isNaN(result.getBlue()));
	}
	
	@Test
	public void testNonCommutativeModulo() {
		Modulo myTree = new Modulo(new X(), new Y());
		double[][] testValues = {{0.7, 0.5}, {0.9, 0.4}, {1, 0.3}};
		
		// Modulo is NOT commutative: x % y != y % x
		for (double[] values : testValues) {
			assertNotEquals(myTree.evaluate(values[0], values[1]), 
			               myTree.evaluate(values[1], values[0]));
		}
	}
	
	@Test
	public void testEqualsModulo() {
		Modulo myTree = new Modulo(new X(), new Y());
		Modulo switchMyTree = new Modulo(new Y(), new X());
		Modulo sameMyTree = new Modulo(new X(), new Y());
		Modulo differentMyTree = new Modulo(new X(), new X());
		
		assertEquals(myTree, myTree);
		assertNotEquals(myTree, switchMyTree); // Order matters for modulo
		assertEquals(myTree, sameMyTree);
		assertNotEquals(myTree, differentMyTree);
		assertNotEquals(differentMyTree, sameMyTree);
	}
	
	@Test
	public void testParseModulo() {
		String stringExpression = "x%y";
		List<Token> tokens = tokenizer.parseTokens(stringExpression);
		assertEquals(new IdentifierToken("x"), tokens.get(0));
		assertEquals(new ModToken(), tokens.get(1));
		assertEquals(new IdentifierToken("y"), tokens.get(2));
		
		ExpressionTreeNode expr = parser.makeExpression("x%y");
		assertEquals(new Modulo(new X(), new Y()), expr);
	}
}
