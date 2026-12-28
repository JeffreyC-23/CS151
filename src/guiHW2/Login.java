package guiHW2;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Login {
    static JFrame frame = new JFrame("Login");
    static JTextField usernameField = new JTextField(20);
    static JPasswordField passwordField = new JPasswordField(20);

    static class SubmitButtonListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            String username = usernameField.getText().trim();
            String password = new String(passwordField.getPassword()).trim();

            if (username.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "All fields must be filled out.", "Error", JOptionPane.ERROR_MESSAGE);
            } else {
                try {
                    if (!UserDatabase.userInSystem(username)) {
                        throw new Exception(username + " is not found in the system.");
                    }

                    User user = UserDatabase.getUser(username);

                    if (!user.getPassword().equals(password)) {
                        throw new Exception("Incorrect password!");
                    }

                    JOptionPane.showMessageDialog(frame, "Login Successful! Welcome, " + user.getFirstName() + " " + user.getLastName(), "Success", JOptionPane.INFORMATION_MESSAGE);
                    frame.dispose();
                    // Optionally, you could show user info here or navigate to the user's profile
                    UserInfoPopup.displayUserInfo(user); // Implement this method if you want to show user info.
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(frame, ex.getMessage(), "Login Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        }
        
    }

    public static void displayLoginForm() {
        frame.setSize(500, 400);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 30, 10, 30);

        JButton submitButton = new JButton("Submit");
        JButton closeButton = new JButton("Back");
        
        Font fieldFont = new Font("Arial", Font.PLAIN, 24);
        usernameField.setFont(fieldFont);
        passwordField.setFont(fieldFont);
        submitButton.setFont(new Font("Arial", Font.BOLD, 14));
        closeButton.setFont(new Font("Arial", Font.BOLD, 14));
        submitButton.addActionListener(new SubmitButtonListener());

        frame.add(new JLabel("Username:"), gbc);
        frame.add(usernameField, gbc);
        frame.add(new JLabel("Password:"), gbc);
        frame.add(passwordField, gbc);
        frame.add(submitButton, gbc);
        frame.add(closeButton, gbc);
        
        frame.setVisible(true);
        
        closeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
               frame.dispose(); // Close the new frame
            }
        });
    }
}
