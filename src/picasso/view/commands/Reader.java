package picasso.view.commands;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JFileChooser;
import javax.swing.JOptionPane;

import picasso.model.Pixmap;
import picasso.parser.Tokenizer;
import picasso.parser.tokens.EOFToken;
import picasso.parser.tokens.Token;
import picasso.util.FileCommand;

/**
 * Open the chosen image file and display in the Pixmap target.
 * 
 * @author Robert C Duvall
 * @author Leon Hoang
 */
public class Reader extends FileCommand<Pixmap> {
	
	private Evaluator evaluator; // a shared evaluator

	/**
	 * Creates a Reader object with a shared evaluator
	 * @param evaluator the evaluator
	 */
	public Reader(Evaluator evaluator) {
		super(JFileChooser.OPEN_DIALOG);
		this.evaluator = evaluator;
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
					List<String> fileContent = readFileContent(fileName);
					
					if (fileContent.isEmpty()) {
						throw new Exception("File contains no valid expressions");
					}
					
					// Refactoring: Use only 1 Evaluator to evaluate all valid expressions
					for (String expression : fileContent) {
						evaluator.setExpression(expression);
						evaluator.execute(target);
					}
					
					//Evaluator evaluator = new Evaluator(fileContent);
					//evaluator.execute(target);

				} catch (Exception e) {
					// ONLY show error dialog to user for actual file/expression errors.
					JOptionPane.showMessageDialog(null, "Error reading expression from file:\n" + e.getMessage(),
							"Error", JOptionPane.ERROR_MESSAGE);
				
				}
			}
		}
	}
	
	/**
	 * Reads entire file and collect all valid expressions in there
	 * @param filename the filename
	 * @return a list of valid expressions in file
	 * @throws IOException if file cannot be read
	 */
	private List<String> readFileContent(String fileName) throws IOException {
		List<String> validExpressions = new ArrayList<>();
		BufferedReader reader = new BufferedReader(new FileReader(fileName));
		//StringBuilder content = new StringBuilder();
		String line;
		Tokenizer tokenizer = new Tokenizer();
		
		while ((line = reader.readLine()) != null) {
			line = line.trim();
			if (line.isEmpty()) {
				continue;
			}
			
			try {
				List<Token> tokens = tokenizer.parseTokens(line);
				if (!tokens.isEmpty() && !tokens.get(0).equals(EOFToken.getInstance())) {
					validExpressions.add(line);
				}
			} catch(Exception e) {
				System.err.println("Skipping valid expression: " + line);
			}
		}
		reader.close();
		
		return validExpressions;
		
//		while ((line = reader.readLine()) != null) {
//			content.append(line).append("\n");
//		}
//		reader.close();
		
//		return content.toString();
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
