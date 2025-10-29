import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SimpleCalculator {
    public static void main(String[] args) {
        // Create main frame
        JFrame frame = new JFrame("Simple Calculator");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(350, 200);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 10));

        // Create components
        JTextField num1Field = new JTextField(8);
        JTextField num2Field = new JTextField(8);

        JButton addButton = new JButton("+");
        JButton subButton = new JButton("−");
        JButton mulButton = new JButton("×");
        JButton divButton = new JButton("÷");

        JLabel resultLabel = new JLabel("Result: ");

        // Add components to frame
        frame.add(new JLabel("Number 1:"));
        frame.add(num1Field);
        frame.add(new JLabel("Number 2:"));
        frame.add(num2Field);

        frame.add(addButton);
        frame.add(subButton);
        frame.add(mulButton);
        frame.add(divButton);
        frame.add(resultLabel);

        // Create ActionListener for all buttons
        ActionListener listener = new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    double num1 = Double.parseDouble(num1Field.getText());
                    double num2 = Double.parseDouble(num2Field.getText());
                    double result = 0;

                    // Check which button was pressed
                    if (e.getSource() == addButton) {
                        result = num1 + num2;
                    } else if (e.getSource() == subButton) {
                        result = num1 - num2;
                    } else if (e.getSource() == mulButton) {
                        result = num1 * num2;
                    } else if (e.getSource() == divButton) {
                        if (num2 == 0) {
                            JOptionPane.showMessageDialog(frame,
                                "Cannot divide by zero!",
                                "Error",
                                JOptionPane.WARNING_MESSAGE);
                            return;
                        }
                        result = num1 / num2;
                    }

                    // Show result
                    resultLabel.setText("Result: " + result);

                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame,
                        "Please enter valid numbers!",
                        "Input Error",
                        JOptionPane.ERROR_MESSAGE);
                }
            }
        };

        // Attach listener to all buttons
        addButton.addActionListener(listener);
        subButton.addActionListener(listener);
        mulButton.addActionListener(listener);
        divButton.addActionListener(listener);

        // Show window
        frame.setVisible(true);
    }
}
