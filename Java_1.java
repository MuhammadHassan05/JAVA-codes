
import javax.swing.*;
import java.awt.*;

import java.awt.event.*;
public class Java_1 {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Login");
        frame.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JLabel label_1 = new JLabel("Username :");
        JTextField userText = new JTextField(15);
        JLabel label_2 = new JLabel("Password :");
        JPasswordField passtext = new JPasswordField(20);
        JButton loginButton = new JButton("Login");

        frame.add(label_1);
        frame.add(userText);
        frame.add(label_2);
        frame.add(passtext);
        frame.add(loginButton);

        frame.setSize(250, 150);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        loginButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String username = userText.getText();
                JOptionPane.showMessageDialog(frame,
                        "Welcome, " + username + "!",
                        "Login Successful",
                        JOptionPane.INFORMATION_MESSAGE);
            }
        });
    }
}
