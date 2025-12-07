package picasso.view.commands;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

import javax.swing.JFileChooser;
import javax.swing.JOptionPane;

import picasso.model.Pixmap;
import picasso.util.FileCommand;

/**
 * Open the chosen image file and display in the Pixmap target.
 * 
 * @author Robert C Duvall
 * @author Leon Hoang
 */
public class Reader extends FileCommand<Pixmap> {

	/**
	 * Creates a Reader object, which prompts users for image files to open
	 */
	public Reader() {
		super(JFileChooser.OPEN_DIALOG);
	}

	/**
	 * Displays the image file on the given target.
	 */
	public void execute(Pixmap target) {
		String fileName = getFileName();

		// If user cancels, fileName will be null - no error thrown
		if (fileName == null) {
			// User cancels opening a file - no errors raised
			return;

		} else {
			// Check file extension to determine type
			if (isImageFile(fileName)) {
				target.read(fileName);
			} else {

				try {
					String fileContent = readFileContent(fileName);
					
					if (fileContent == null || fileContent.trim().isEmpty()) {
						throw new Exception("File is empty");
					}
					
					// Refactoring: Use only 1 Evaluator
					Evaluator evaluator = new Evaluator(fileContent);
					evaluator.execute(target);
					
					// Read expression from file
//					BufferedReader reader = new BufferedReader(new FileReader(fileName));
//					String line;
//					boolean foundExpression = false;
//
//					// Read lines until we find a non-comment, non-empty line
//					while ((line = reader.readLine()) != null) {
//						line = line.trim();
//						// Skip empty lines and comment lines
//						if (!line.isEmpty() && !line.startsWith("//")) {
//							//expression = line;
//							//break;
//							Evaluator evaluator = new Evaluator(line);
//							evaluator.execute(target);
//							foundExpression = true;
//						}
//					}
//					reader.close();
//
//					// Check empty files or null expression
//					//if (expression == null || expression.trim().isEmpty()) {
//					if (!foundExpression) {
//						throw new Exception("File is empty or contains no expression");
//					}
//
//					// Use Evaluator to generate image from expression
//					//Evaluator evaluator = new Evaluator(expression);
//					//evaluator.execute(target);

				} catch (Exception e) {
					// ONLY show error dialog to user for actual file/expression errors.
					//if (fileName != null && !fileName.trim().isEmpty()) {
						JOptionPane.showMessageDialog(null, "Error reading expression from file:\n" + e.getMessage(),
								"Error", JOptionPane.ERROR_MESSAGE);
				
				}
			}
		}
	}
	
	/**
	 * Reads entire file content as a single string. Tokenizer will handle comment
	 * removal already.
	 * @param filename the filename
	 * @throws IOException
	 */
	private String readFileContent(String fileName) throws IOException {
		BufferedReader reader = new BufferedReader(new FileReader(fileName));
		StringBuilder content = new StringBuilder();
		String line;
		
		while ((line = reader.readLine()) != null) {
			content.append(line).append("\n");
		}
		reader.close();
		
		return content.toString();
	}

	/**
	 * Checks if file is an image based on extension
	 * 
	 * @param fileName the file name
	 * @return true if it's an image file, false otherwise
	 */
	private boolean isImageFile(String fileName) {
		String lower = fileName.toLowerCase();
		return lower.endsWith(".jpg") || lower.endsWith(".jpeg") || lower.endsWith(".png") || lower.endsWith(".gif")
				|| lower.endsWith(".bmp");
	}
}
