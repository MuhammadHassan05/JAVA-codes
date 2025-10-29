import javax.swing.*;
import java.awt.*;

public class FeedbackForm {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Feedback Form");
        frame.setLayout(new GridLayout(4, 2, 5, 5));

        // Components
        JLabel nameLabel = new JLabel("Name:");
        JTextField nameField = new JTextField();

        JLabel feedbackLabel = new JLabel("Feedback:");
        JTextArea feedbackArea = new JTextArea(3, 15);
        JScrollPane scrollPane = new JScrollPane(feedbackArea);

        JButton submitBtn = new JButton("Submit");
        JButton clearBtn = new JButton("Clear");

        // Actions
        submitBtn.addActionListener(e -> {
            String name = nameField.getText().trim();
            String feedback = feedbackArea.getText().trim();
            if (name.isEmpty() || feedback.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Please fill all fields!", "Error", JOptionPane.ERROR_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(frame, "Thank you, " + name + "!\nYour feedback has been recorded.");
            }
        });

        clearBtn.addActionListener(e -> {
            nameField.setText("");
            feedbackArea.setText("");
        });

        // Add to frame
        frame.add(nameLabel);
        frame.add(nameField);
        frame.add(feedbackLabel);
        frame.add(scrollPane);
        frame.add(submitBtn);
        frame.add(clearBtn);

        frame.setSize(400, 250);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
