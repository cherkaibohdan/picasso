package tests;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import picasso.parser.ExpressionTreeGenerator;
import picasso.parser.Tokenizer;
import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.RgbToYCrCb;
import picasso.parser.language.expressions.Log;
import picasso.parser.language.expressions.Exp;
import picasso.parser.language.expressions.Tan;
import picasso.parser.language.expressions.Abs;
import picasso.parser.language.expressions.Addition;
import picasso.parser.language.expressions.RGBColor;
import picasso.parser.language.expressions.Sin;
import picasso.parser.language.expressions.X;
import picasso.parser.language.expressions.Y;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.chars.LeftParenToken;
import picasso.parser.tokens.chars.RightParenToken;
import picasso.parser.tokens.functions.RgbToYCrCbToken;

/**
 * Unit tests for the rgbToYCrCb function
 * 
 * @author Leon Hoang
 */
class RgbToYCrCbTests {
	private static ExpressionTreeGenerator parser;
	private Tokenizer tokenizer;
	
	/**
	 * @throws java.lang.Exception
	 */
	@BeforeAll
	static void setUpBeforeClass() throws Exception {
		parser = new ExpressionTreeGenerator();
	}
	
	@BeforeEach
	public void setUp() throws Exception {
		tokenizer = new Tokenizer();
	}
	
	@Test
	public void testRgbToYCrCbEvaluation() {
		RgbToYCrCb myTree = new RgbToYCrCb(new X());
		
		// At x=0: RGB(0,0,0) -> Y=0, Cb=0, Cr=0
		assertEquals(new RGBColor(0, 0, 0), myTree.evaluate(0, -1));

		double y1 = 1 * 0.2989 + 1 * 0.5866 + 1 * 0.1145;
		double cb1 = 1 * (-0.1687) + 1 * (-0.3312) + 1 * 0.5;
		double cr1 = 1 * 0.5000 + 1 * (-0.4183) + 1 * (-0.0816);
		RGBColor result1 = myTree.evaluate(1, .5);
		assertEquals(y1, result1.getRed(), 0.0001);
		assertEquals(cb1, result1.getGreen(), 0.0001);
		assertEquals(cr1, result1.getBlue(), 0.0001);
		
		// At x=-1: RGB(-1,-1,-1)
		double yNeg1 = -1 * 0.2989 + -1 * 0.5866 + -1 * 0.1145;
		double cbNeg1 = -1 * (-0.1687) + -1 * (-0.3312) + -1 * 0.5;
		double crNeg1 = -1 * 0.5000 + -1 * (-0.4183) + -1 * (-0.0816);
		RGBColor resultNeg1 = myTree.evaluate(-1, -1);
		assertEquals(yNeg1, resultNeg1.getRed(), 0.0001);
		assertEquals(cbNeg1, resultNeg1.getGreen(), 0.0001);
		assertEquals(crNeg1, resultNeg1.getBlue(), 0.0001);
		
		// Test with different x values (all grayscale)
		double[] tests = {-1, -.5, 0, .5, 1};
		for (double testVal : tests) {
			double expectedY = testVal * 0.2989 + testVal * 0.5866 + testVal * 0.1145;
			double expectedCb = testVal * (-0.1687) + testVal * (-0.3312) + testVal * 0.5;
			double expectedCr = testVal * 0.5000 + testVal * (-0.4183) + testVal * (-0.0816);
			
			RGBColor result = myTree.evaluate(testVal, -.7);
			assertEquals(expectedY, result.getRed(), 0.0001);
			assertEquals(expectedCb, result.getGreen(), 0.0001);
			assertEquals(expectedCr, result.getBlue(), 0.0001);
			
			result = myTree.evaluate(testVal, testVal);
			assertEquals(expectedY, result.getRed(), 0.0001);
			assertEquals(expectedCb, result.getGreen(), 0.0001);
			assertEquals(expectedCr, result.getBlue(), 0.0001);
		}
	}
	
	@Test
	public void testRGBToYCrCbWithColorInput() {

		// We'll test with pure red: RGB(1, 0, 0)
		ExpressionTreeNode redColor = new ExpressionTreeNode() {
			@Override
			public RGBColor evaluate(double x, double y) {
				return new RGBColor(1, 0, 0);
			}
		};
		
		RgbToYCrCb myTree = new RgbToYCrCb(redColor);

		double expectedY = 1 * 0.2989 + 0 * 0.5866 + 0 * 0.1145;
		double expectedCb = 1 * (-0.1687) + 0 * (-0.3312) + 0 * 0.5;
		double expectedCr = 1 * 0.5000 + 0 * (-0.4183) + 0 * (-0.0816);
		RGBColor result = myTree.evaluate(0, 0);
		assertEquals(expectedY, result.getRed(), 0.0001);
		assertEquals(expectedCb, result.getGreen(), 0.0001);
		assertEquals(expectedCr, result.getBlue(), 0.0001);
		
		// Test with pure blue: RGB(0, 0, 1)
		ExpressionTreeNode blueColor = new ExpressionTreeNode() {
			@Override
			public RGBColor evaluate(double x, double y) {
				return new RGBColor(0, 0, 1);
			}
		};
		
		RgbToYCrCb blueTree = new RgbToYCrCb(blueColor);
		double expectedYBlue = 0 * 0.2989 + 0 * 0.5866 + 1 * 0.1145;
		double expectedCbBlue = 0 * (-0.1687) + 0 * (-0.3312) + 1 * 0.5;
		double expectedCrBlue = 0 * 0.5000 + 0 * (-0.4183) + 1 * (-0.0816);
		RGBColor resultBlue = blueTree.evaluate(0, 0);
		assertEquals(expectedYBlue, resultBlue.getRed(), 0.0001);
		assertEquals(expectedCbBlue, resultBlue.getGreen(), 0.0001);
		assertEquals(expectedCrBlue, resultBlue.getBlue(), 0.0001);
	}
	
	@Test
	public void rgbToYCrCbFunctionTests() {
		ExpressionTreeNode e = parser.makeExpression("rgbToYCrCb(x)");
		assertEquals(new RgbToYCrCb(new X()), e);
		
		e = parser.makeExpression("rgbToYCrCb(y)");
		assertEquals(new RgbToYCrCb(new Y()), e);
		
		e = parser.makeExpression("rgbToYCrCb(x + y)");
		assertEquals(new RgbToYCrCb(new Addition(new X(), new Y())), e);
	}
	
	@Test
	public void testToString() {
		ExpressionTreeNode rgbToYCrCbY = new RgbToYCrCb(new Y());
		assertEquals("RgbToYCrCb(y)", rgbToYCrCbY.toString());
		
		ExpressionTreeNode rgbToYCrCbX = new RgbToYCrCb(new X());
		assertEquals("RgbToYCrCb(x)", rgbToYCrCbX.toString());
	}
	
	@Test
	public void testEquals() {
		ExpressionTreeNode rgbToYCrCb = new RgbToYCrCb(new Y());
		ExpressionTreeNode rgbToYCrCbSame = new RgbToYCrCb(new Y());
		ExpressionTreeNode rgbToYCrCbDifferent = new RgbToYCrCb(new X());
		ExpressionTreeNode tan = new Tan(new Y());
		ExpressionTreeNode abs = new Abs(new Y());
		ExpressionTreeNode sin = new Sin(new Y());
		ExpressionTreeNode log = new Log(new Y());
		ExpressionTreeNode exp = new Exp(new Y());
		
		assertEquals(rgbToYCrCb, rgbToYCrCb);
		assertEquals(rgbToYCrCbSame, rgbToYCrCb);
		assertNotEquals(rgbToYCrCb, rgbToYCrCbDifferent);
		assertNotEquals(rgbToYCrCbSame, rgbToYCrCbDifferent);
		assertNotEquals(rgbToYCrCb, tan);
		assertNotEquals(rgbToYCrCb, abs);
		assertNotEquals(rgbToYCrCb, sin);
		assertNotEquals(rgbToYCrCb, log);
		assertNotEquals(rgbToYCrCb, exp);
	}
	
	@Test
	public void testTokenizeBasicFunctionExpression() {
		String expression = "rgbToYCrCb(x)";
		List<Token> tokens = tokenizer.parseTokens(expression);
		assertEquals(new RgbToYCrCbToken(), tokens.get(0));
		assertEquals(new LeftParenToken(), tokens.get(1));
		assertEquals(new IdentifierToken("x"), tokens.get(2));
		assertEquals(new RightParenToken(), tokens.get(3));
	}
}