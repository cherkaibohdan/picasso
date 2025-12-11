package picasso.view;

import java.awt.BorderLayout;

import javax.swing.*;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;

import picasso.model.Pixmap;
import picasso.util.Command;
import picasso.util.ThreadedCommand;
import picasso.view.commands.*;

/**
 * Main container for the Picasso application
 *
 * @author Robert Duvall (rcd@cs.duke.edu)
 * @author Leon Hoang
 * @author Bohdan Cherkai
 * @author Rihards Paradnieks
 */
@SuppressWarnings("serial")
public class Frame extends JFrame {

	// Instance variable for user input
	private static JTextField expressionInput;
	// expressionsLibraryDropdown
	public static JComboBox<String> assignmentsLibraryDropdown;
	
	private JLabel statusLabel;

	// Instance variables - history tracking
	private List<String> expressionHistory;
	private int historyIndex;

	public Frame(Dimension size) {
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		
		statusLabel = new JLabel("     Zoom: 100%   x=0.000   y=0.000   Domain: [-1,1] x [-1,1]");
		
		// Initialize history array list
		expressionHistory = new ArrayList<>();
		historyIndex = -1;

		// create GUI components
		Canvas canvas = new Canvas(this);
		canvas.setSize(size);

		// add commands to test here
		ButtonPanel commands = new ButtonPanel(canvas);

		// Handling user input
		expressionInput = new JTextField(50); // text box is 50 columns wide
		
		// Refactor: Create one shared evaluator 
		Evaluator sharedEvaluator = new Evaluator(expressionInput);
		canvas.setEvaluator(sharedEvaluator);
		commands.add("Open", new Reader(expressionInput));

		// Add key listener for up and down arrow navigation
		expressionInput.addKeyListener(new KeyAdapter() {
			@Override
			public void keyPressed(KeyEvent e) {
				// Up arrow - go back in history
				if (e.getKeyCode() == KeyEvent.VK_UP) {
					navigateHistory(-1);
					e.consume();
				}
				// Down arrow - go forward in history
				else if (e.getKeyCode() == KeyEvent.VK_DOWN) {
					navigateHistory(1);
					e.consume();
				}
			}
		});

		// Enter key handling -> save to history the user input
		expressionInput.addActionListener(e -> {
			String expression = expressionInput.getText();
			
			// Check if expression is empty
			if (expression == null || expression.trim().isEmpty()) {
				JOptionPane.showMessageDialog(null, "No expression input", 
					"Error", JOptionPane.ERROR_MESSAGE);
				return;
			}
			
			if (expression != null && !expression.trim().isEmpty()) {
				try {
					// Creates a ThreadedCommand Object for Evaluate and Enter.
					ThreadedCommand<Pixmap> expressionAction = new ThreadedCommand<Pixmap>(canvas,
							sharedEvaluator);

					// expressionInput.addActionListener(e -> {
					// Trigger evaluation when pressing Enter
					expressionAction.execute(canvas.getPixmap());
					canvas.refresh();

					addToHistory(expression);
				} catch (Exception ex) {
					// Don't add to history if error raised in evaluating
					System.err.println("Error evaluating expression: " + ex.getMessage());
				}
			}
		});


		// Evaluate command that adds input to history
		Command<Pixmap> evaluateCommand = new Command<Pixmap>() {
			public void execute(Pixmap target) {
				// Add to history before evaluating
				String expression = expressionInput.getText();
				// Check if expression is empty
				if (expression == null || expression.trim().isEmpty()) {
					JOptionPane.showMessageDialog(null, "No expression input", 
						"Error", JOptionPane.ERROR_MESSAGE);
					return;
				}
				if (expression != null && !expression.trim().isEmpty()) {
					try {
						// Creates a ThreadedCommand Object for Evaluate and Enter.
						ThreadedCommand<Pixmap> expressionAction = new ThreadedCommand<Pixmap>(canvas,
								sharedEvaluator);
						expressionAction.execute(canvas.getPixmap());
						canvas.refresh();

						addToHistory(expression);
					} catch (Exception ex) {
						// Don't add to history if error raised in evaluating
						System.err.println("Error evaluating expression: " + ex.getMessage());
					}
				}
			}
		};
		
		Command<Pixmap> resetZoom = new Command<Pixmap>() {
			public void execute(Pixmap target) {
				canvas.resetZoom();
			}
		};

		commands.add("Evaluate", evaluateCommand);
		commands.add("Save", new Writer());
		commands.add("Reset Zoom", resetZoom);

		// creating the dropDown
		assignmentsLibraryDropdown = new JComboBox<>();
		commands.add(assignmentsLibraryDropdown);
		assignmentsLibraryDropdown.setPreferredSize(new Dimension(100, 25));
		// actionListener for when the user selects one of the assignments in the
		// dropDown
		assignmentsLibraryDropdown.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String assignmentSelected = (String) assignmentsLibraryDropdown.getSelectedItem();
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
		getContentPane().add(statusLabel, BorderLayout.SOUTH);
		pack();
		
		canvas.setStatusLabel(statusLabel);
	}

	/**
	 * updates the DropDown Library of assignments from the GUI text entry box if
	 * the variable hasn't been seen before -> adds it to the end if the variable is
	 * already present, replaces the expression
	 * 
	 */
	public static void updateTheDropDown() {
		//because updateTheDropDown gets called in line 48 of AssignmentAnalyzer, the tests would not run because expressionInput is not up yet (it's null) when the tests are running
		if (expressionInput == null) {
			return;
		}
		String inputString = expressionInput.getText();
		// Collapse multiple whitespaces into a single space
		String entry = inputString.replaceAll("\\s+", " ");
		// Check if this is an assignment (contains '=')
		int indexOfEqualsInEntry = entry.indexOf("=");
		if (indexOfEqualsInEntry == -1) {
			// Not an assignment, don't add to dropdown
			return;
		}
		// flag that the assignment has been replaced
		boolean itemRepeated = false;
		// check if the variable name already exists in the dropDown
		for (int i = 0; i < Frame.assignmentsLibraryDropdown.getItemCount(); i++) {
			String item = (String) Frame.assignmentsLibraryDropdown.getItemAt(i);
			//int indexOfEqualsInEntry = entry.indexOf("=");
			if (item.indexOf("=") == indexOfEqualsInEntry
					&& item.startsWith(entry.substring(0, indexOfEqualsInEntry))) {
				assignmentsLibraryDropdown.removeItemAt(i);
				assignmentsLibraryDropdown.insertItemAt(entry, i);
				assignmentsLibraryDropdown.setSelectedIndex(i);
				itemRepeated = true;
				break;
			}
		}
		if (!itemRepeated) {
			Frame.assignmentsLibraryDropdown.addItem(entry);
			assignmentsLibraryDropdown.setSelectedIndex(assignmentsLibraryDropdown.getItemCount() - 1);
		}
	}

	/**
	 * Add expression to history
	 * 
	 * @param expression the input expression
	 */
	private void addToHistory(String expression) {
		// Don't add if the same as last entry
		if (!expressionHistory.isEmpty() && expressionHistory.get(expressionHistory.size() - 1).equals(expression)) {
			historyIndex = expressionHistory.size();
			return;
		}

		expressionHistory.add(expression);
		historyIndex = expressionHistory.size(); // point to after last entry
	}

	/**
	 * Navigate through input history
	 * 
	 * @param direction -1 for up arrow (going back), 1 for down array (going
	 *                  forward)
	 */
	private void navigateHistory(int direction) {
		if (expressionHistory.isEmpty()) {
			return;
		}

		// Update history index
		historyIndex += direction;

		// Clamp to valid range
		if (historyIndex < 0) {
			historyIndex = 0;
		} else if (historyIndex >= expressionHistory.size()) {
			historyIndex = expressionHistory.size();
			expressionInput.setText(""); // Clear text box
			return;
		}

		// Display expression at the current index
		expressionInput.setText(expressionHistory.get(historyIndex));
	}
}
