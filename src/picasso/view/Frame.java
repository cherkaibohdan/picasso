package picasso.view;

import java.awt.BorderLayout;
import javax.swing.*;
import java.awt.Dimension;
import java.util.Map;

import picasso.model.Pixmap;
import picasso.parser.IdentifierAnalyzer;
import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Addition;
import picasso.parser.language.expressions.Constant;
import picasso.parser.language.expressions.Sin;
import picasso.parser.language.expressions.X;
import picasso.parser.language.expressions.Y;
import picasso.util.ThreadedCommand;
import picasso.view.commands.*;

/**
 * Main container for the Picasso application
 *
 * @author Robert Duvall (rcd@cs.duke.edu)
 * 
 */
@SuppressWarnings("serial")
public class Frame extends JFrame {
	
	// Instance variable for user input
	private JTextField expressionInput;

	
	//
	//expressionsLibraryDropdown
	public static JComboBox assignmentsLibraryDropdown;
	
	
	public Frame(Dimension size) {
		setDefaultCloseOperation(EXIT_ON_CLOSE);

		// create GUI components
		Canvas canvas = new Canvas(this);
		canvas.setSize(size);
	
		// add commands to test here
		ButtonPanel commands = new ButtonPanel(canvas);
		
		// Handling user input
		expressionInput = new JTextField(50); // text box is 50 columns wide
		//Creates a ThreadedCommand Object for Evaluate and Enter.
		ThreadedCommand<Pixmap> expressionAction = new ThreadedCommand<Pixmap>(canvas, new Evaluator(expressionInput));
		
		expressionInput.addActionListener(e -> {
			// Trigger evaluation when pressing Enter
			expressionAction.execute(canvas.getPixmap());
			canvas.refresh();
		});
		
		commands.add("Open", new Reader());
		commands.add("Evaluate", expressionAction);
		commands.add("Save", new Writer());
		
		
		
		
		//
		//creating the dropDown
		assignmentsLibraryDropdown = new JComboBox(); 
		commands.add(assignmentsLibraryDropdown);	
		assignmentsLibraryDropdown.setPreferredSize(new Dimension(100, 25));
		
		
		//
		//actionListener for when the user selects one of the assignments in the dropDown
		
		
		
		
		
		
		
		
		// Create a panel to hold the text field and buttons
		JPanel commandPanel = new JPanel(new BorderLayout());
		commandPanel.add(expressionInput, BorderLayout.NORTH);
		commandPanel.add(commands, BorderLayout.SOUTH);

		// add our container to Frame and show it
		getContentPane().add(canvas, BorderLayout.CENTER);
		getContentPane().add(commandPanel, BorderLayout.NORTH);
		pack();
	}
}
