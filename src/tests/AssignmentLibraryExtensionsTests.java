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
import picasso.parser.language.expressions.RGBColor;
import picasso.parser.language.expressions.Sin;
import picasso.parser.language.expressions.X;
import picasso.parser.language.expressions.Y;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.operations.PlusToken;
import picasso.view.Frame;

/**
 * 
 * 
 * @author Bohdan Cherkai
 */
class AssignmentLibraryExtensionsTests {
	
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
	
	//clear the variables?
	
	
	
//	//tests if a simple assignment is added to the LibraryDropdown
//	@Test
//	public void testAddingEntriesToTheDropDown() {
//		String testInput = "a = 1 + x";
//		parser.makeExpression(testInput);
//		String result = (String) Frame.assignmentsLibraryDropdown.getItemAt(0);
//		assertEquals(testInput, result);
//		
//	}
}
	