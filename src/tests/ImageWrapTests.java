package tests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import java.util.List;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import picasso.parser.ExpressionTreeGenerator;
import picasso.parser.IdentifierAnalyzer;
import picasso.parser.Tokenizer;
import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Addition;
import picasso.parser.language.expressions.Ceil;
import picasso.parser.language.expressions.Image;
import picasso.parser.language.expressions.ImageWrap;
import picasso.parser.language.expressions.Multiplication;
import picasso.parser.language.expressions.RGBColor;
import picasso.parser.language.expressions.X;
import picasso.parser.language.expressions.Y;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.ImageToken;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.chars.CommaToken;
import picasso.parser.tokens.chars.LeftParenToken;
import picasso.parser.tokens.chars.RightParenToken;
import picasso.parser.tokens.functions.ImageWrapToken;
import picasso.parser.tokens.operations.PlusToken;

/**
 * ImageWrap tests
 * 
 * @author Rihards Paradnieks
 */
class ImageWrapTests {

	private static ExpressionTreeGenerator parser;
	private Tokenizer tokenizer;

	/**
	 * Just need to get the semantic analyzer once. Calling getInstance again
	 * doesn't get a new/fresh instance.
	 * 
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
	public void testImageEvaluation() {
		
		Image image = new Image("foo.jpg");
		ImageWrap myTree = new ImageWrap("foo.jpg", new Addition(new X(), new X()), new Y());
		
		assertEquals(image.evaluate(0.5, -1), myTree.evaluate(-0.75, -1)); // x+x = -1.5 wraps to 0.5
		assertEquals(image.evaluate(1, 1), myTree.evaluate(0.5, 1));
		assertEquals(image.evaluate(0, -0.32), myTree.evaluate(1, -0.32));
		assertEquals(image.evaluate(-0.5, 0.123), myTree.evaluate(0.75, 0.123));
		assertEquals(image.evaluate(-1, 0), myTree.evaluate(-0.5, 0));
		

	}

	@Test
	public void imageWrapFunctionTests() {
		ExpressionTreeNode e = parser.makeExpression("imageWrap(\"foo.jpg\", x+x, y)");
		assertEquals(new ImageWrap("foo.jpg", new Addition(new X(), new X()), new Y()), e);

		e = parser.makeExpression("imageWrap(\"foo.jpg\", x+x, y) + [-1,1,1]");
		assertEquals(new Addition(new ImageWrap("foo.jpg", new Addition(new X(), new X()), new Y()), 
				new RGBColor(-1,1,1)), e);
		
		e = parser.makeExpression("imageWrap(\"foo.jpg\", x+x, y) * imageWrap(\"vortex.jpg\", x*x, y)");
		assertEquals(new Multiplication(new ImageWrap("foo.jpg", new Addition(new X(), new X()), new Y()),
				new ImageWrap("vortex.jpg", new Multiplication(new X(), new X()), new Y())), e);
	}

	@Test
	public void testToString() {
		ExpressionTreeNode imageWrap = new ImageWrap("foo.jpg", new X(), new Y());
		assertEquals("ImageWrap(foo.jpg, x, y)", imageWrap.toString());
	}

	@Test
	public void testEquals() {
		ExpressionTreeNode imageWrap = new ImageWrap("foo.jpg", new Addition(new X(), new X()), new Y());
		ExpressionTreeNode imageWrapSame = new ImageWrap("foo.jpg", new Addition(new X(), new X()), new Y());
		ExpressionTreeNode imageWrapDifferent = new ImageWrap("foo.jpg", new Multiplication(new X(), new X()), new Y());
		ExpressionTreeNode imageWrapDifferentImage = new ImageWrap("vortex.jpg", new Addition(new X(), new X()), new Y());
		ExpressionTreeNode x = new X();
		ExpressionTreeNode ceil = new Ceil(new X());
		

		assertEquals(imageWrap, imageWrap);
		assertEquals(imageWrapSame, imageWrap);

		assertNotEquals(imageWrap, imageWrapDifferent);
		assertNotEquals(imageWrapDifferent, imageWrapSame);
		assertNotEquals(imageWrapDifferentImage, imageWrap);
		
		assertNotEquals(imageWrap, x);
		assertNotEquals(imageWrap, ceil);

	}
	
	@Test
	public void testImageWrapWithAssignedImage() {
		IdentifierAnalyzer.setMapExpressionTreeNode("a", new Image("foo.jpg"));
		
		ExpressionTreeNode e = parser.makeExpression("imageWrap(a, x+x, y)");
		assertEquals(new ImageWrap("foo.jpg", new Addition(new X(), new X()), new Y()), e);
		
	}

	@Test
	public void testTokenizeBasicFunctionExpression() {
		String expression = "imageWrap(\"foo.jpg\", x+x, y)";
		List<Token> tokens = tokenizer.parseTokens(expression);
		
		assertEquals(new ImageWrapToken(), tokens.get(0));
		assertEquals(new LeftParenToken(), tokens.get(1));
		assertEquals(new ImageToken("foo.jpg"), tokens.get(2));
		assertEquals(new CommaToken(), tokens.get(3));
		assertEquals(new IdentifierToken("x"), tokens.get(4));
		assertEquals(new PlusToken(), tokens.get(5));
		assertEquals(new IdentifierToken("x"), tokens.get(6));
		assertEquals(new CommaToken(), tokens.get(7));
		assertEquals(new IdentifierToken("y"), tokens.get(8));
		assertEquals(new RightParenToken(), tokens.get(9));
		
	}
	

}
