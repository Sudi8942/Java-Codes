
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Calculator extends JFrame implements ActionListener {
    // Components
    private JLabel firstNumberLabel, secondNumberLabel, resultLabel;
    private JTextField firstNumberField, secondNumberField, resultField;
    private JButton addButton, subButton, mulButton, resetButton;

    public Calculator()
    {                                                          
        setTitle("Calculator");
        setSize(300, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(4, 2));

        // Initialize components
        firstNumberLabel = new JLabel("Enter the First Number:");
        secondNumberLabel = new JLabel("Enter the Second Number:");
        resultLabel = new JLabel("Result:");
        firstNumberField = new JTextField(10);
        secondNumberField = new JTextField(10);
        resultField = new JTextField(10);
        resultField.setEditable(false); // Make result field non-editable
        addButton = new JButton("Add");
        subButton = new JButton("Sub");
        mulButton = new JButton("MUL");
        resetButton = new JButton("Reset");

        // Add action listeners to buttons
        addButton.addActionListener(this);
        subButton.addActionListener(this);
        mulButton.addActionListener(this);
        resetButton.addActionListener(this);

        // Add components to the frame
        add(firstNumberLabel);
        add(firstNumberField);
        add(secondNumberLabel);
        add(secondNumberField);
        add(resultLabel);
        add(resultField);
        add(addButton);
        add(subButton);
        add(mulButton);
        add(resetButton);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == addButton) {
            performOperation('+');
        } else if (e.getSource() == subButton) {
            performOperation('-');
        } else if (e.getSource() == mulButton) {
            performOperation('*');
        } else if (e.getSource() == resetButton) {
            resetFields();
        }
    }

    private void performOperation(char operator) {
        try {
            double num1 = Double.parseDouble(firstNumberField.getText());
            double num2 = Double.parseDouble(secondNumberField.getText());
            double result = 0;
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
            }
            resultField.setText(Double.toString(result));
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid input. Please enter valid numbers.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void resetFields() {
        firstNumberField.setText("");
        secondNumberField.setText("");
        resultField.setText("");
    }

    public static void main(String[] args) {
        new Calculator();
    }
}
    

