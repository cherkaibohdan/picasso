package tests;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import picasso.parser.ExpressionTreeGenerator;
import picasso.parser.Tokenizer;
import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.YCrCbToRGB;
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
import picasso.parser.tokens.functions.YCrCbToRGBToken;

/**
 * Unit tests for the YCrCbToRGB function
 * 
 * @author Leon Hoang
 */
class YCrCbToRGBTests {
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
	public void testYCrCbToRGBEvaluation() {
		YCrCbToRGB myTree = new YCrCbToRGB(new X());
		
		// At x=0: YCrCb(0,0,0) -> RGB(0,0,0)
		assertEquals(new RGBColor(0, 0, 0), myTree.evaluate(0, -1));

		double expectedR1 = 1 + 1 * 1.4022;
		double expectedG1 = 1 + 1 * (-0.3456) + 1 * (-0.7145);
		double expectedB1 = 1 + 1 * 1.7710;
		assertEquals(new RGBColor(expectedR1, expectedG1, expectedB1), myTree.evaluate(1, .5));
		
		// At x=-1: YCrCb(-1,-1,-1) treated as Y=-1, Cb=-1, Cr=-1
		double expectedRNeg1 = -1 + (-1) * 1.4022;
		double expectedGNeg1 = -1 + (-1) * (-0.3456) + (-1) * (-0.7145);
		double expectedBNeg1 = -1 + (-1) * 1.7710;
		assertEquals(new RGBColor(expectedRNeg1, expectedGNeg1, expectedBNeg1), myTree.evaluate(-1, -1));
	}
	
	@Test
	public void testYCrCbToRGBWithSpecificInput() {
		// Test with Y=0.2989, Cb=-0.1687, Cr=0.5000 (which came from pure red RGB(1,0,0))
		ExpressionTreeNode yCrCbColor = new ExpressionTreeNode() {
			@Override
			public RGBColor evaluate(double x, double y) {
				return new RGBColor(0.2989, -0.1687, 0.5000);
			}
		};
		
		YCrCbToRGB myTree = new YCrCbToRGB(yCrCbColor);
		double expectedR = 0.2989 + 0.5000 * 1.4022;
		double expectedG = 0.2989 + (-0.1687) * (-0.3456) + 0.5000 * (-0.7145);
		double expectedB = 0.2989 + (-0.1687) * 1.7710;
		
		RGBColor result = myTree.evaluate(0, 0);
		assertEquals(expectedR, result.getRed(), 0.0001);
		assertEquals(expectedG, result.getGreen(), 0.0001);
		assertEquals(expectedB, result.getBlue(), 0.0001);
		
		// Test with Y=0.1145, Cb=0.5, Cr=-0.0816 (which came from pure blue RGB(0,0,1))
		ExpressionTreeNode yCrCbBlue = new ExpressionTreeNode() {
			@Override
			public RGBColor evaluate(double x, double y) {
				return new RGBColor(0.1145, 0.5, -0.0816);
			}
		};
		
		YCrCbToRGB blueTree = new YCrCbToRGB(yCrCbBlue);

		double expectedRBlue = 0.1145 + (-0.0816) * 1.4022;
		double expectedGBlue = 0.1145 + 0.5 * (-0.3456) + (-0.0816) * (-0.7145);
		double expectedBBlue = 0.1145 + 0.5 * 1.7710;
		
		RGBColor resultBlue = blueTree.evaluate(0, 0);
		assertEquals(expectedRBlue, resultBlue.getRed(), 0.0001);
		assertEquals(expectedGBlue, resultBlue.getGreen(), 0.0001);
		assertEquals(expectedBBlue, resultBlue.getBlue(), 0.0001);
	}
	
	
	@Test
	public void yCrCbToRGBFunctionTests() {
		ExpressionTreeNode e = parser.makeExpression("yCrCbToRGB(x)");
		assertEquals(new YCrCbToRGB(new X()), e);
		
		e = parser.makeExpression("yCrCbToRGB(y)");
		assertEquals(new YCrCbToRGB(new Y()), e);
		
		e = parser.makeExpression("yCrCbToRGB(x + y)");
		assertEquals(new YCrCbToRGB(new Addition(new X(), new Y())), e);
	}
	
	@Test
	public void testToString() {
		ExpressionTreeNode yCrCbToRGBY = new YCrCbToRGB(new Y());
		assertEquals("YCrCbToRGB(y)", yCrCbToRGBY.toString());
		
		ExpressionTreeNode yCrCbToRGBX = new YCrCbToRGB(new X());
		assertEquals("YCrCbToRGB(x)", yCrCbToRGBX.toString());
	}
	
	@Test
	public void testEquals() {
		ExpressionTreeNode yCrCbToRGB = new YCrCbToRGB(new Y());
		ExpressionTreeNode yCrCbToRGBSame = new YCrCbToRGB(new Y());
		ExpressionTreeNode yCrCbToRGBDifferent = new YCrCbToRGB(new X());
		ExpressionTreeNode rgbToYCrCb = new RgbToYCrCb(new Y());
		ExpressionTreeNode tan = new Tan(new Y());
		ExpressionTreeNode abs = new Abs(new Y());
		ExpressionTreeNode sin = new Sin(new Y());
		ExpressionTreeNode log = new Log(new Y());
		ExpressionTreeNode exp = new Exp(new Y());
		
		assertEquals(yCrCbToRGB, yCrCbToRGB);
		assertEquals(yCrCbToRGBSame, yCrCbToRGB);
		assertNotEquals(yCrCbToRGB, yCrCbToRGBDifferent);
		assertNotEquals(yCrCbToRGBSame, yCrCbToRGBDifferent);
		assertNotEquals(yCrCbToRGB, rgbToYCrCb);
		assertNotEquals(yCrCbToRGB, tan);
		assertNotEquals(yCrCbToRGB, abs);
		assertNotEquals(yCrCbToRGB, sin);
		assertNotEquals(yCrCbToRGB, log);
		assertNotEquals(yCrCbToRGB, exp);
	}
	
	@Test
	public void testTokenizeBasicFunctionExpression() {
		String expression = "yCrCbToRGB(x)";
		List<Token> tokens = tokenizer.parseTokens(expression);
		assertEquals(new YCrCbToRGBToken(), tokens.get(0));
		assertEquals(new LeftParenToken(), tokens.get(1));
		assertEquals(new IdentifierToken("x"), tokens.get(2));
		assertEquals(new RightParenToken(), tokens.get(3));
	}
}