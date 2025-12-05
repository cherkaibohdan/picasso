package picasso.parser.language.expressions;

import java.awt.*;
import java.awt.image.*;
import java.io.*;
import javax.imageio.*;

import picasso.parser.ParseException;
import picasso.parser.language.ExpressionTreeNode;

/**
 * This class is fully implemented from using Pixmap code, except for a evaluate method. 
 * 
 * Based on FAQ: "Check out Pixmap for its code related to images. (You don't need to use a Pixmap object itself, 
 * necessarily, because that's more than what you need; just copy and adapt the relevant parts in your code.)"
 * 
 * @author Rihards Paradnieks
 */
public class Image extends ExpressionTreeNode {
	public static final Dimension DEFAULT_SIZE = new Dimension(300, 300);
	public static final Color DEFAULT_COLOR = Color.BLACK;
	public static final String DEFAULT_NAME = "Picasso";
	
	private static final String IMAGE_DIR = "images" + File.separator;
	private String myFileName;
	private BufferedImage myImage;
	private Dimension mySize;

	
	/**
	 * Create an image from the given local file
	 * 
	 * @param fileName complete pathname of local file
	 */
	public Image(String fileName) {
		if (fileName == null) {
			createImage(DEFAULT_SIZE.width, DEFAULT_SIZE.height, DEFAULT_COLOR);
		} else {
			read(fileName);
		}
	}

	/**
	 * Returns the name of the image
	 * 
	 * @return the name of the image
	 */
	public String getName() {
		int index = myFileName.lastIndexOf(File.separator);
		if (index >= 0)
			return myFileName.substring(index + 1);
		else
			return myFileName;
	}

	/**
	 * Determine if the given (x,y) coordinate is within the bounds of this image.
	 * 
	 * @param x the x coordinate
	 * @param y the y coordinate
	 * @return true if the given (x,y) coordinate is within the bounds of this
	 *         image.
	 */
	public boolean isInBounds(int x, int y) {
		return (0 <= x && x < mySize.width) && (0 <= y && y < mySize.height);
	}

	public Dimension getSize() {
		return new Dimension(mySize);
	}

	/**
	 * Returns the color of the pixel at the given (x,y) coordinate if the
	 * coordinate is within the bounds of the image; otherwise returns the default
	 * color
	 * 
	 * @param x the x coordinate
	 * @param y the y coordinate
	 * @return the color of the pixel at the given (x,y) coordinate if the
	 *         coordinate is within the bounds of the image; otherwise returns the
	 *         default color
	 */
	public Color getColor(int x, int y) {
		if (isInBounds(x, y))
			return new Color(myImage.getRGB(x, y));
		else
			return DEFAULT_COLOR;
	}

	public void setColor(int x, int y, Color value) {
		if (isInBounds(x, y)) {
			myImage.setRGB(x, y, value.getRGB());
		}
	}

	public void setSize(Dimension size) {
		setSize(size.width, size.height);
	}

	/**
	 * Changes the size of the image to the given width and height
	 * 
	 * @param width  the new width of the image
	 * @param height the new height of the image
	 */
	public void setSize(int width, int height) {
		if (width != mySize.width || height != mySize.height) {
			Dimension newSize = new Dimension(width, height);
			if (width > mySize.width || height > mySize.height) {
				myImage = copyImage(mySize, newSize, myImage);
			} else {
				// TODO: BUGBUG: scale image down instead?
				myImage = myImage.getSubimage(0, 0, width, height);
			}
			mySize = newSize;
		}
	}

	/**
	 * Read the image named by fileName
	 * 
	 * @param fileName the name of the image file to be read in
	 */
	public void read(String fileName) {
		try {
			myFileName = IMAGE_DIR + fileName;
			// System.out.println(new File(myFileName).getAbsolutePath());
			myImage = ImageIO.read(new File(myFileName));
			mySize = new Dimension(myImage.getWidth(), myImage.getHeight());
		} catch (IOException e) {
			createImage(DEFAULT_SIZE.width, DEFAULT_SIZE.height, DEFAULT_COLOR);
			e.printStackTrace();
			throw new ParseException("Couldn't read the image \"" + fileName + "\" - displaying default");
		}
	}

	/**
	 * Write the current image to a file as a jpg.
	 * 
	 * @param fileName the name of the file to write the image to
	 */
	public void write(String fileName) {
		try {
			ImageIO.write(myImage, "jpg", new File(fileName));
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public void paint(Graphics pen) {
		pen.drawImage(myImage, 0, 0, mySize.width, mySize.height, null);
	}

	private void createImage(int width, int height, Color color) {
		myFileName = DEFAULT_NAME;
		myImage = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
		mySize = new Dimension(width, height);
		for( int i=0; i < width; i++ ) {
			for(int j=0; j<width; j++ ) {
				setColor(i, j, color);
			}
		}
	}

	private BufferedImage copyImage(Dimension from, Dimension to, BufferedImage original) {
		int[] data = new int[from.width * from.height];
		original.getRGB(0, 0, from.width, from.height, data, 0, from.width);

		BufferedImage result = new BufferedImage(to.width, to.height, BufferedImage.TYPE_INT_RGB);
		result.setRGB(0, 0, from.width, from.height, data, 0, from.width);
		return result;
	}
	
	@Override
	public RGBColor evaluate(double x, double y) {
		// given x (or y) coordinate in [-1,1] should first convert it to the image space domain.
		// first, we understand that we have a [-1,1]x[-1,1] space given x and y.
		// but an image is represented in [0, width-1]x[0,height-1] space, so we want to get there.
		
		// so we first normalize each coordinate that is, we map f: [-1,1] -> [0,1], where -1 -> 0, and 1 -> 1
		// and this map is just f(x) = (x+1)/2, so
		
		double convertedX = (x+1)/2.0;
		double convertedY = (y+1)/2.0;
		
		// now we need to map the normalized coordinate to the image space. That is, we want to define 
		// f: [0,1] -> [0, upperBound - 1], where 0 -> 0 and 1 -> upperBound-1, where [0, upperBound-1] is basically 
		// [0, height-1] in y direction and [0, width - 1] in x direction. This is given by f(x) = x*(upperBound-1). 
		
		int xPixel = (int) (convertedX * (myImage.getWidth() - 1));
		int yPixel = (int) (convertedY * (myImage.getHeight() - 1));
		
		
		return new RGBColor(this.getColor(xPixel, yPixel));
	}
	
	@Override
	public boolean equals(Object o) {
		if (o == this) {
			return true;
		}
		
		// instance of Image
		if (!(o instanceof Image)) {
			return false;
		}

		// Make sure the objects are the same type

		if (o.getClass() != this.getClass()) {
			return false;
		}

		Image bo = (Image) o;

		// check if all parameters are equal
		if (!this.getName().equals(bo.getName())) {
			return false;
		}
		if (!this.getSize().equals(bo.getSize())) {
			return false;
		}
		int width = this.getSize().width;
		int height = this.getSize().height;
		for (int imageY = 0; imageY < height; imageY++) {
			for (int imageX = 0; imageX < width; imageX++) {
				if (!this.getColor(imageX, imageY).equals(bo.getColor(imageX, imageY))) {
					return false;
				}
			}
		}
		
		return true;
	}
	
	@Override
	public String toString() {
		String classname = this.getClass().getName();
		return classname.substring(classname.lastIndexOf(".") + 1) + "(\"" + this.getName() + "\")";
	}
}
