/**
 * 
 */
package tests;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Stack;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import picasso.parser.ExpressionTreeGenerator;
import picasso.parser.tokens.ColorToken;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.NumberToken;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.functions.ExpToken;
import picasso.parser.tokens.functions.FloorToken;
import picasso.parser.tokens.functions.SinToken;
import picasso.parser.tokens.operations.AssignmentToken;
import picasso.parser.tokens.operations.CaretToken;
import picasso.parser.tokens.operations.InvertToken;
import picasso.parser.tokens.operations.PlusToken;
import picasso.parser.tokens.operations.StarToken;

/**
 * 
 * @author Rihards Paradnieks
 */
class OrderOfOperationsTests {
	
	private static ExpressionTreeGenerator parser;
	
	@BeforeEach
	public void setUp() throws Exception {
		parser = new ExpressionTreeGenerator();
	}
	
	
	@Test
	void multiplyHigherThanAdd() {
		Stack<Token> postfix = parser.infixToPostfix("x+floor(y)*x");
		
		Stack<Token> actual = new Stack<>();
		actual.push(new IdentifierToken("x"));
		actual.push(new IdentifierToken("y"));
		actual.push(new FloorToken());
		actual.push(new IdentifierToken("x"));
		actual.push(new StarToken());
		actual.push(new PlusToken());
		
		assertEquals(actual, postfix);
	}
	
	@Test
	void parenthesesWins() {
		Stack<Token> postfix = parser.infixToPostfix("(x+floor(y))*x");
		
		Stack<Token> actual = new Stack<>();
		actual.push(new IdentifierToken("x"));
		actual.push(new IdentifierToken("y"));
		actual.push(new FloorToken());
		actual.push(new PlusToken());
		actual.push(new IdentifierToken("x"));
		actual.push(new StarToken());
		
		assertEquals(actual, postfix);
	}
	
	@Test
	void assignmentLowestPrecedence() {
		Stack<Token> postfix = parser.infixToPostfix("a = x+floor(y)*x");
		
		Stack<Token> actual = new Stack<>();
		actual.push(new IdentifierToken("a"));
		actual.push(new IdentifierToken("x"));
		actual.push(new IdentifierToken("y"));
		actual.push(new FloorToken());
		actual.push(new IdentifierToken("x"));
		actual.push(new StarToken());
		actual.push(new PlusToken());
		actual.push(new AssignmentToken());
		
		assertEquals(actual, postfix);
	}
	
	@Test
	void exponentiationHigherThanMultiply() {
		Stack<Token> postfix = parser.infixToPostfix("x*floor(y)^x");
		
		Stack<Token> actual = new Stack<>();
		actual.push(new IdentifierToken("x"));
		actual.push(new IdentifierToken("y"));
		actual.push(new FloorToken());
		actual.push(new IdentifierToken("x"));
		actual.push(new CaretToken());
		actual.push(new StarToken());
		
		assertEquals(actual, postfix);
	}
	
	@Test
	void exponentiationHigherThanMultiply2() {
		Stack<Token> postfix = parser.infixToPostfix("x^floor(y)*x");
		
		Stack<Token> actual = new Stack<>();
		actual.push(new IdentifierToken("x"));
		actual.push(new IdentifierToken("y"));
		actual.push(new FloorToken());
		actual.push(new CaretToken());
		actual.push(new IdentifierToken("x"));
		actual.push(new StarToken());
		
		assertEquals(actual, postfix);
	}

	@Test
	void negationHigherThanExponentiation() {
		Stack<Token> postfix = parser.infixToPostfix("!x^[-1,0,1]");
		
		Stack<Token> actual = new Stack<>();
		actual.push(new IdentifierToken("x"));
		actual.push(new InvertToken());
		actual.push(new ColorToken(-1,0,1));
		actual.push(new CaretToken());
		
		assertEquals(actual, postfix);
		
	}
	
	@Test
	void manyOperatorsTest() {
		Stack<Token> postfix = parser.infixToPostfix("a = !sin(x) + (!x + y) * exp(y) ^ x");

		Stack<Token> actual = new Stack<>();
		actual.push(new IdentifierToken("a"));
		actual.push(new IdentifierToken("x"));
		actual.push(new SinToken());
		actual.push(new InvertToken());
		actual.push(new IdentifierToken("x"));
		actual.push(new InvertToken());
		actual.push(new IdentifierToken("y"));
		actual.push(new PlusToken());
		actual.push(new IdentifierToken("y"));
		actual.push(new ExpToken());
		actual.push(new IdentifierToken("x"));
		actual.push(new CaretToken());
		actual.push(new StarToken());
		actual.push(new PlusToken());
		actual.push(new AssignmentToken());
		
		assertEquals(actual, postfix);
	}
}
