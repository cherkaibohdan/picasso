package picasso.parser.tokens;

/**
 * Represents an image
 * 
 * @author Rihards Paradnieks
 * 
 */
public class ImageToken extends Token {

	private final String myName;

	public ImageToken(String value) {
		super("Image Token");
		myName = value;
	}

	public boolean equals(Object o) {
		if( o == this ) {
			return true;
		}
		if (!(o instanceof ImageToken)) {
			return false;
		}
		ImageToken other = (ImageToken) o;
		return myName.equals(other.myName);
	}

	/**
	 * Returns the image's name
	 * @return the image's name
	 */
	public String getName() {
		return myName;
	}

	public String toString() {
		return super.toString() + ": " + myName;
	}

	@Override
	public boolean isConstant() {
		return false;
	}

	@Override
	public boolean isFunction() {
		return false;
	}

}
