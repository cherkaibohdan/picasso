package picasso.parser;

import java.util.Stack;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.Token;
import picasso.view.Frame;

/**
 * Handles parsing the "=" assignment sign
 * 
 * @author Bohdan Cherkai
 */
public class AssignmentAnalyzer implements SemanticAnalyzerInterface {
	@Override
	public ExpressionTreeNode generateExpressionTree(Stack<Token> tokens) {
//		for (Token t : tokens) {
//			System.out.println(t);
//		}


		
		//pops the equality sign
		tokens.pop();
		//gets the expression on the right side of the equals
		ExpressionTreeNode expr = SemanticAnalyzer.getInstance().generateExpressionTree(tokens);
		//check if the right side is an expression and not a null
		if (expr == null) {
			throw new ParseException("expected expression");
		}
		
		

		
		//check if the stack is empty to make sure the identifier has been passed
		if (tokens.size() == 0) {
			throw new ParseException("expected Variable Name");
		}
		
		//pops the variableToken and checks if it's an Identifier
		//check if there is something to pop

		//check is the variable is null
		Token variable = tokens.pop();
		//checks if the assignment follows the proper format
		if (variable instanceof IdentifierToken) {
			//casts it to the Identifier type so we can call the getName method
			IdentifierToken variableToken = (IdentifierToken) variable;
			//gets the variable name
			String variableName = variableToken.getName();
			//check if the variable is x or y
			if (variableName.equals("x") || variableName.equals("y")) {
				throw new ParseException("x and y cannot be used as assignment names");
			}
			//adds the key/value to the Map
			//use a setter instead. don't put directly
			IdentifierAnalyzer.setMapExpressionTreeNode(variableName, expr);
			
			
			
			
			
			
			//call the Frame to update the dropdown
			//directly add the to the dropdown
			
			String entry = variableName + "=" + expr;
			//flag that the item has been replaced
			boolean itemRepeated = false;
			//check if the variable name already exists in the dropDown
			for (int i = 0; i < Frame.assignmentsLibraryDropdown.getItemCount(); i++) {
				String item = (String) Frame.assignmentsLibraryDropdown.getItemAt(i);
				if (item.startsWith(variableName)) {
					Frame.assignmentsLibraryDropdown.removeItemAt(i);
					Frame.assignmentsLibraryDropdown.insertItemAt(entry, i);
					itemRepeated = true;
					break; 
				}			
			}
			if (!itemRepeated) {
				Frame.assignmentsLibraryDropdown.addItem(entry);
			}
			
			
			//get the text from the text field
			//make a method in the frame that assignmentanalyzer accesses
			//fix the starts with cause a = 1 and abeneezer start with the same
			
			
			
			
			
			
			//it doesn't actually need to return anything since we don't paint the assignment, but this method requires a return 
			return expr;
		} else {
			//rename the argument. probably parse exception
			throw new ParseException("Assignments must follow this format: variable = expression. Used " + variable + " as variable.");
		}
	}
}












