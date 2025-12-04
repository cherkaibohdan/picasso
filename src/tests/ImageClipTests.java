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
import picasso.parser.language.expressions.ImageClip;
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
import picasso.parser.tokens.functions.ImageClipToken;
import picasso.parser.tokens.operations.PlusToken;

/**
 * ImageClip tests
 * 
 * @author Rihards Paradnieks
 */
class ImageClipTests {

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
		ImageClip myTree = new ImageClip("foo.jpg", new Addition(new X(), new X()), new Y());
		
		assertEquals(image.evaluate(0.2, -1), myTree.evaluate(0.1, -1));
		assertEquals(image.evaluate(1, 1), myTree.evaluate(0.5, 1));
		assertEquals(image.evaluate(1, 1), myTree.evaluate(0.9, 1)); // anything above 0.5 should also give same as (1,1) since 0.5+0.5 >= 1 and we clamp
		assertEquals(image.evaluate(-0.32, 0.123), myTree.evaluate(-0.16, 0.123));
		assertEquals(image.evaluate(-1, 0), myTree.evaluate(-0.973113321, 0));
		

	}

	@Test
	public void imageClipFunctionTests() {
		ExpressionTreeNode e = parser.makeExpression("imageClip(\"foo.jpg\", x+x, y)");
		assertEquals(new ImageClip("foo.jpg", new Addition(new X(), new X()), new Y()), e);

		e = parser.makeExpression("imageClip(\"foo.jpg\", x+x, y) + [-1,1,1]");
		assertEquals(new Addition(new ImageClip("foo.jpg", new Addition(new X(), new X()), new Y()), 
				new RGBColor(-1,1,1)), e);
		
		e = parser.makeExpression("imageClip(\"foo.jpg\", x+x, y) * imageClip(\"vortex.jpg\", x*x, y)");
		assertEquals(new Multiplication(new ImageClip("foo.jpg", new Addition(new X(), new X()), new Y()),
				new ImageClip("vortex.jpg", new Multiplication(new X(), new X()), new Y())), e);
	}

	@Test
	public void testToString() {
		ExpressionTreeNode imageClip = new ImageClip("foo.jpg", new X(), new Y());
		assertEquals("ImageClip(foo.jpg, x, y)", imageClip.toString());
	}

	@Test
	public void testEquals() {
		ExpressionTreeNode imageClip = new ImageClip("foo.jpg", new Addition(new X(), new X()), new Y());
		ExpressionTreeNode imageClipSame = new ImageClip("foo.jpg", new Addition(new X(), new X()), new Y());
		ExpressionTreeNode imageClipDifferent = new ImageClip("foo.jpg", new Multiplication(new X(), new X()), new Y());
		ExpressionTreeNode imageClipDifferentImage = new ImageClip("vortex.jpg", new Addition(new X(), new X()), new Y());
		ExpressionTreeNode x = new X();
		ExpressionTreeNode ceil = new Ceil(new X());
		

		assertEquals(imageClip, imageClip);
		assertEquals(imageClipSame, imageClip);

		assertNotEquals(imageClip, imageClipDifferent);
		assertNotEquals(imageClipDifferent, imageClipSame);
		assertNotEquals(imageClipDifferentImage, imageClip);
		
		assertNotEquals(imageClip, x);
		assertNotEquals(imageClip, ceil);

	}
	
//	@Test
//	public void testImageClipWithAssignedImage() {
//		// TODO - after Bohdan implements setting an expression might need changing
//		IdentifierAnalyzer.setMapExpressionTreeNode("a", new Image("foo.jpg"));
//		
//		ExpressionTreeNode e = parser.makeExpression("imageClip(a, x+x, y)");
//		assertEquals(new ImageClip("foo.jpg", new Addition(new X(), new X()), new Y()), e);
//		
//	}

	@Test
	public void testTokenizeBasicFunctionExpression() {
		String expression = "imageClip(\"foo.jpg\", x+x, y)";
		List<Token> tokens = tokenizer.parseTokens(expression);
		
		assertEquals(new ImageClipToken(), tokens.get(0));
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
