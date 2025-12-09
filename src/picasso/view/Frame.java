package picasso.view;

import java.awt.BorderLayout;
import javax.swing.*;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import picasso.model.Pixmap;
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
	private static JTextField expressionInput;

	
	
	
	//
	//expressionsLibraryDropdown
	public static JComboBox<String> assignmentsLibraryDropdown;
	
	
	
	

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
		assignmentsLibraryDropdown = new JComboBox<>(); 
		commands.add(assignmentsLibraryDropdown);	
		assignmentsLibraryDropdown.setPreferredSize(new Dimension(100, 25));
		//
		//actionListener for when the user selects one of the assignments in the dropDown
		assignmentsLibraryDropdown.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.out.println("dropBox changed");
				String assignmentSelected = (String) assignmentsLibraryDropdown.getSelectedItem(); 
				System.out.println("new item selected = " + assignmentSelected);
				expressionInput.setText(assignmentSelected);
			}
		});
	
		
		// Create a panel to hold the text field and buttons
		JPanel commandPanel = new JPanel(new BorderLayout());
		commandPanel.add(expressionInput, BorderLayout.NORTH);
		commandPanel.add(commands, BorderLayout.SOUTH);

		// add our container to Frame and show it
		getContentPane().add(canvas, BorderLayout.CENTER);
		getContentPane().add(commandPanel, BorderLayout.NORTH);
		pack();
	}
	
	
	
	
	/**
	 * updates the DropDown of assignments with the newest user input
	 * 
	 */
	public static void updateTheDropDown() {
		String inputString = expressionInput.getText();        
        // Collapse multiple whitespaces into a single space
        String entry = inputString.replaceAll("\\s+", " ");
		//flag that the item has been replaced
		boolean itemRepeated = false;
		//check if the variable name already exists in the dropDown
		for (int i = 0; i < Frame.assignmentsLibraryDropdown.getItemCount(); i++) {
			String item = (String) Frame.assignmentsLibraryDropdown.getItemAt(i);
			int indexOfEqualsInEntry = entry.indexOf("=");
			if (item.indexOf("=") == indexOfEqualsInEntry && item.startsWith(entry.substring(0, indexOfEqualsInEntry))) {
				assignmentsLibraryDropdown.removeItemAt(i);
				assignmentsLibraryDropdown.insertItemAt(entry, i);
				assignmentsLibraryDropdown.setSelectedIndex(i);
				System.out.println("set on a new selected index");
				itemRepeated = true;
				break; 
			}			
		}
		if (!itemRepeated) {
			Frame.assignmentsLibraryDropdown.addItem(entry);
			assignmentsLibraryDropdown.setSelectedIndex(assignmentsLibraryDropdown.getItemCount()-1);
		}
	}
	
}
