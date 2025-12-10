package tests;

import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import picasso.parser.ExpressionTreeGenerator;
import picasso.parser.IdentifierAnalyzer;
import picasso.parser.ParseException;
import picasso.parser.language.expressions.X;

/**
 * Tests of incorrect parsing of strings by the ExpressionTreeGenerator
 * 
 * @author Sara Sprenkle
 * 
 */
public class ErrorParsedEvaluatedTests {

	private ExpressionTreeGenerator parser;

	@BeforeEach
	public void setUp() throws Exception {
		parser = new ExpressionTreeGenerator();
	}

	@Test
	public void errorConstantExpressionTest() {
		assertThrows(ParseException.class, () -> {
			parser.makeExpression("- 7");
		});
	}

	@Test
	public void errorUnrecognizedInputTest() {
		assertThrows(ParseException.class, () -> {
			parser.makeExpression("b");
		});
	}

	@Test
	public void errorTooFewArgsTest() {
		assertThrows(ParseException.class, () -> {
			parser.makeExpression("( .7 + )");
		});
	}

	@Test
	public void errorExtraOperandTest() {
		assertThrows(ParseException.class, () -> {
			parser.makeExpression("( .7 + .3 .5)");
		});
	}

	@Test
	public void errorExtraOperandTest2() {
		assertThrows(ParseException.class, () -> {
			parser.makeExpression("( .7 * .3 ) .5");
		});
	}

	@Test
	public void errorMissingRightParenTest() {
		assertThrows(ParseException.class, () -> {
			parser.makeExpression("( .7 * .3");
		});
	}

	@Test
	public void errorMissingLeftParenTest() {
		assertThrows(ParseException.class, () -> {
			parser.makeExpression(".7 * .3 )");
		});
	}
	
	@Test
	public void errorMissingFunctionParenTest() {
		assertThrows(ParseException.class, () -> {
			parser.makeExpression("floor(x");
		});
	}
	
	@Test
	public void errorFirstArgNotImageOrVariableForImageClip() {
		assertThrows(ParseException.class, () -> {
			parser.makeExpression("imageClip(sin(x), x+x, y)");
		});
		
		assertThrows(ParseException.class, () -> {
			parser.makeExpression("imageWrap(sin(x), x+x, y)");
		});
	}
	
	@Test
	public void errorFirstArgVariableButNoImageForImageClip() {
		IdentifierAnalyzer.setMapExpressionTreeNode("p", new X());
		
		assertThrows(ParseException.class, () -> {
			parser.makeExpression("imageClip(p, x+x, y)");
		});
		
		assertThrows(ParseException.class, () -> {
			parser.makeExpression("imageWrap(p, x+x, y)");
		});
	}

	@Test
	public void errorAssignmentStartsWithNonIdentifier() {
		
		assertThrows(ParseException.class, () -> {
			parser.makeExpression("1 = sin(x)");
		});
		
	}
	
	@Test
	public void errorAssignedNullExpression() {
		
		assertThrows(ParseException.class, () -> {
			parser.makeExpression("c = ");
		});
		
	}
	
	@Test
	public void errorMandelbrotIter() {
		
		assertThrows(ParseException.class, () -> {
			parser.makeExpression("mandelbrot(sin(x))");
		});
		
	}
	
}
