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
			e.printStackTrace();
			throw new ParseException("Couldn't read the image \"" + fileName + "\"");
		}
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

	/**
	 * A function that normalizes each coordinate that is, 
	 * we map f: [-1,1] -> [0,1], where -1 -> 0, and 1 -> 1
	 * 
	 * @param component - the coordinate in the domain space [-1,1].
	 * @return the mapped component in the domain space [0,1]
	 */
	
	public static double normalized(double component) {
		return (component+1)/2.0;
		
	}
	
	/**
	 * A function that scales a normalized coordinate from the domain [0,1] to scale [-min, max].
	 * The map is a simple map, following f:[0,1] -> [min,max], where 0->min, 1->max.
	 * This is given by a function defined as f:= min + component*(max - min), eg.
	 * f(0) = min, f(1) = max.
	 * 
	 * 
	 * @param component - already normalized component in the domain space [0,1]
	 * @param min - the minimum of the scaled space
	 * @param max - the maximum of the scaled space
	 * @return pixel mapped to the domain space [min, max]
	 */
	public static double mapToScale(double component, double min, double max) {
		return min + component * (max-min);
	}
	
	
	@Override
	public RGBColor evaluate(double x, double y) {
		
		double convertedX = normalized(x);
		double convertedY = normalized(y);
		
		int xPixel = (int) mapToScale(convertedX, 0, myImage.getWidth() - 1);
		int yPixel = (int) mapToScale(convertedY, 0, myImage.getHeight() - 1);
		
		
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
