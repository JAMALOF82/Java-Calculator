import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Calculator implements ActionListener {

	JFrame frame; // the main window of the calculator
	JTextField textfield; // the display box where numbers and results appear
	JButton[] numberButtons = new JButton[10]; // array to store buttons
	JButton[] functionButtons = new JButton[8];
	JButton addButton, subButton, mulButton, divButton;
	JButton decButton, equButton, delButton, clrButton;
	JPanel panel; // group all buttons together in a layout

	Font myFont = new Font("LCDMono", Font.PLAIN, 32);
	
	double num1 = 0, num2 = 0, result = 0;
	char operator;

	Calculator() {

		frame = new JFrame("Calculator");
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setSize(500, 600);
		frame.setLayout(null); // turning off the automatic layout manager for the frame.(WE do it manually via
								// setBounds)

		textfield = new JTextField(); // create the display box
		textfield.setBounds(50, 25, 300, 50); // position (x=50, y=25), width=300, height=50
		textfield.setFont(myFont); // use your custom font
		textfield.setEditable(true); // user can’t type manually

		// --- create function buttons ---
		addButton = new JButton("+");
		subButton = new JButton("-");
		mulButton = new JButton("*");
		divButton = new JButton("/");
		decButton = new JButton(".");
		equButton = new JButton("=");
		delButton = new JButton("Delete");
		clrButton = new JButton("Clear");

		// put them into the functionButtons array
		functionButtons[0] = addButton;
		functionButtons[1] = subButton;
		functionButtons[2] = mulButton;
		functionButtons[3] = divButton;
		functionButtons[4] = decButton;
		functionButtons[5] = equButton;
		functionButtons[6] = delButton;
		functionButtons[7] = clrButton;

		// Loop for function buttons (+, -, *, /, ., =, Delete, Clear)
		for (int i = 0; i < 8; i++) {
			functionButtons[i].addActionListener(this);
			functionButtons[i].setFont(myFont);
			functionButtons[i].setFocusable(false);
		}

		// Loop for number buttons (0–9)
		for (int i = 0; i < numberButtons.length; i++) {
			numberButtons[i] = new JButton(String.valueOf(i));
			numberButtons[i].addActionListener(this);
			numberButtons[i].setFont(myFont);
			numberButtons[i].setFocusable(false);
		}

		delButton.setBounds(50, 430, 145, 50); // x=50, y=430, width=145, height=50
		clrButton.setBounds(205, 430, 145, 50); // x=205, y=430, width=145, height=50

		panel = new JPanel();
		panel.setBounds(50, 100, 300, 300); // position (x=50, y=100), size (width=300, height=300)
		panel.setLayout(new GridLayout(4, 4, 10, 10)); // 4 rows, 4 columns, 10px gaps
		panel.setBackground(Color.GRAY); // set background color

		panel.add(numberButtons[1]);
		panel.add(numberButtons[2]);
		panel.add(numberButtons[3]);
		panel.add(addButton);
		panel.add(numberButtons[4]);
		panel.add(numberButtons[5]);
		panel.add(numberButtons[6]);
		panel.add(subButton);
		panel.add(numberButtons[7]);
		panel.add(numberButtons[8]);
		panel.add(numberButtons[9]);
		panel.add(mulButton);
		panel.add(decButton);
		panel.add(numberButtons[0]);
		panel.add(equButton);
		panel.add(divButton);

		frame.add(panel);
		frame.add(delButton);
		frame.add(clrButton);
		frame.add(textfield); // add it to the main window
		frame.setVisible(true);
	}

	public static void main(String[] args) {

		Calculator calc = new Calculator();
	}

	@Override
	public void actionPerformed(ActionEvent e) {

		// digits 0–9
		for (int i = 0; i < 10; i++) {
			if (e.getSource() == numberButtons[i]) {
				textfield.setText(textfield.getText().concat(String.valueOf(i)));
				return;
			}
		}

		// decimal point
		if (e.getSource() == decButton) {
			if (!textfield.getText().contains(".")) { // prevent multiple dots
				textfield.setText(textfield.getText().concat("."));
			}
			return;
		}

		// + operator
		if (e.getSource() == addButton) {
			num1 = Double.parseDouble(textfield.getText().isEmpty() ? "0" : textfield.getText());
			operator = '+';
			textfield.setText("");
			return;
		}

		// - operator
		if (e.getSource() == subButton) {
			num1 = Double.parseDouble(textfield.getText().isEmpty() ? "0" : textfield.getText());
			operator = '-';
			textfield.setText("");
			return;
		}

		// * operator
		if (e.getSource() == mulButton) {
			num1 = Double.parseDouble(textfield.getText().isEmpty() ? "0" : textfield.getText());
			operator = '*';
			textfield.setText("");
			return;
		}

		// / operator
		if (e.getSource() == divButton) {
			num1 = Double.parseDouble(textfield.getText().isEmpty() ? "0" : textfield.getText());
			operator = '/';
			textfield.setText("");
			return;
		}

		// equals =
		if (e.getSource() == equButton) {
			num2 = Double.parseDouble(textfield.getText().isEmpty() ? "0" : textfield.getText());
			switch (operator) {
			case '+':
				result = num1 + num2;
				break;
			case '-':
				result = num1 - num2;
				break;
			case '*':
				result = num1 * num2;
				break;
			case '/':
				result = (num2 == 0) ? Double.NaN : num1 / num2;
				break; // simple /0 guard
			}
			textfield.setText(String.valueOf(result));
			num1 = result; // allow chaining operations
			return;
		}

		// clear (Clear)
		if (e.getSource() == clrButton) {
			textfield.setText("");
			num1 = num2 = result = 0;
			operator = '\0';
			return;
		}

		// delete last char (Delete)
		if (e.getSource() == delButton) {
			String s = textfield.getText();
			if (!s.isEmpty()) {
				textfield.setText(s.substring(0, s.length() - 1));
			}
		}
	}

}
