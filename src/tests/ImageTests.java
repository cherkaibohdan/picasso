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
import picasso.parser.language.expressions.Ceil;
import picasso.parser.language.expressions.Image;
import picasso.parser.language.expressions.Multiplication;
import picasso.parser.language.expressions.RGBColor;
import picasso.parser.language.expressions.X;
import picasso.parser.tokens.ImageToken;
import picasso.parser.tokens.Token;

/**
 * Image tests
 * 
 * @author Rihards Paradnieks
 */
class ImageTests {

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
		double epsilon = 0.01;
		
		Image myTree = new Image("testImage.jpg"); // test image is just the expression floor(x)
		
		// only testing and I am testing doubles so that I can have some epsilon or error and for
		// floor(x), all colors are the same so I can just use red color in case of some float pt error
		assertEquals(new RGBColor(-1, -1, -1).getRed(), myTree.evaluate(-1, -1).getRed(), epsilon); // top-left is black
		assertEquals(new RGBColor(0, 0, 0).getRed(), myTree.evaluate(1, -1).getRed(), epsilon); //top-right is gray
		assertEquals(new RGBColor(-1, -1, -1).getRed(), myTree.evaluate(-1, 1).getRed(), epsilon); //bottom-left is black
		assertEquals(new RGBColor(0, 0, 0).getRed(), myTree.evaluate(1, 1).getRed(), epsilon); // bottom-right is gray

	}

	@Test
	public void imageFunctionTests() {
		ExpressionTreeNode e = parser.makeExpression("\"foo.jpg\"");
		assertEquals(new Image("foo.jpg"), e);

		e = parser.makeExpression("\"foo.jpg\" + [-1,1,1]");
		assertEquals(new Addition(new Image("foo.jpg"), new RGBColor(-1,1,1)), e);
		
		e = parser.makeExpression("\"foo.jpg\" * \"vortex.jpg\"");
		assertEquals(new Multiplication(new Image("foo.jpg"), new Image("vortex.jpg")), e);
	}

	@Test
	public void testToString() {
		ExpressionTreeNode image = new Image("foo.jpg");
		assertEquals("Image(\"foo.jpg\")", image.toString());
	}

	@Test
	public void testEquals() {
		ExpressionTreeNode image = new Image("foo.jpg");
		ExpressionTreeNode imageSame = new Image("foo.jpg");
		ExpressionTreeNode imageDifferent = new Image("vortex.jpg");
		ExpressionTreeNode x = new X();
		ExpressionTreeNode ceil = new Ceil(new X());
		

		assertEquals(image, image);
		assertEquals(imageSame, image);

		assertNotEquals(image, imageDifferent);
		assertNotEquals(imageDifferent, imageSame);
		
		assertNotEquals(image, x);
		assertNotEquals(image, ceil);

	}

	@Test
	public void testTokenizeBasicFunctionExpression() {
		String expression = "\"foo.jpg\"";
		List<Token> tokens = tokenizer.parseTokens(expression);
		
		assertEquals(new ImageToken("foo.jpg"), tokens.get(0));
		assertEquals(1, tokens.size());
		
	}
	

}
