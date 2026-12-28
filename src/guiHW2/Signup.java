package guiHW2;

import java.awt.*;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

import javax.swing.*;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class Signup extends JFrame {
    static JTextField firstNameText = new JTextField(20);
    static JTextField lastNameText = new JTextField(20);
    static JTextField emailText = new JTextField(20);
    static JPasswordField passwordText = new JPasswordField(20); // Changed to JPasswordField for better security

    static JLabel firstName = new JLabel("First Name:");
    static JLabel lastName = new JLabel("Last Name:");
    static JLabel email = new JLabel("Email:");
    static JLabel password = new JLabel("Password:");

    public void openSignup() {
        JFrame newFrame = new JFrame("Signup");
        newFrame.setSize(600, 500);
        newFrame.setLocationRelativeTo(null); // Center the frame on the screen
        newFrame.setLayout(new GridBagLayout());
        newFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // Only close new frame

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 30, 10, 30);

        // Style labels
        firstName.setFont(new Font("Arial", Font.BOLD, 16));
        lastName.setFont(new Font("Arial", Font.BOLD, 16));
        email.setFont(new Font("Arial", Font.BOLD, 16));
        password.setFont(new Font("Arial", Font.BOLD, 16));

        // Set font and preferred size for text fields
        Font fieldFont = new Font("Arial", Font.PLAIN, 16); // Match the Login field font size
        firstNameText.setFont(fieldFont);
        lastNameText.setFont(fieldFont);
        emailText.setFont(fieldFont);
        passwordText.setFont(fieldFont);

        // Set preferred size for text fields (optional)
        firstNameText.setPreferredSize(new Dimension(150, 30)); // Adjust size as needed
        lastNameText.setPreferredSize(new Dimension(150, 30));
        emailText.setPreferredSize(new Dimension(150, 30));
        passwordText.setPreferredSize(new Dimension(150, 30));

        JPanel signUpPanel = new JPanel();
        signUpPanel.setLayout(new GridLayout(8, 2, 10, 10));
        signUpPanel.add(firstName);
        signUpPanel.add(firstNameText);
        signUpPanel.add(lastName);
        signUpPanel.add(lastNameText);
        signUpPanel.add(email);
        signUpPanel.add(emailText);
        signUpPanel.add(password);
        signUpPanel.add(passwordText);

        // Create a label and a button for the new frame
        JPanel buttons = new JPanel();
        JButton signupButton = new JButton("Sign Up");
        JButton closeButton = new JButton("Back");

        // Button action listener to close the new frame
        closeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                newFrame.dispose(); // Close the new frame
            }
        });

        StoringFile file = new StoringFile();

        signupButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String fName = firstNameText.getText(); // Rename local variable
                String lName = lastNameText.getText(); // Rename local variable
                String password = passwordText.getText();
                String em = emailText.getText();
                if (fName.isEmpty() || lName.isEmpty() || password.isEmpty()) {
                    JOptionPane.showMessageDialog(newFrame, "Please fill in all fields.", "Error", JOptionPane.ERROR_MESSAGE);
                } else {
                    // Validate the password
                    Password passwordChecker = new Password(); // Instantiate Password class
                    String validation = passwordChecker.validatePassword(password); // Call validatePassword

                    if (!validation.equals("Valid")) {
                        JOptionPane.showMessageDialog(newFrame, validation, "Password Error", JOptionPane.ERROR_MESSAGE);
                    } else {
                        // Generate username
                        String username = generateUsername(fName, lName);
                        file.saveUserInfo(fName, lName, em, username, password);
                        JOptionPane.showMessageDialog(newFrame, "Your username is: " + username, "Signup Successful", JOptionPane.INFORMATION_MESSAGE);
                        newFrame.dispose();
                    }
                }
            }
        });

        // Add components to the new frame
        buttons.add(signupButton, gbc);
        buttons.add(closeButton, gbc);
        newFrame.add(signUpPanel, gbc);
        newFrame.add(buttons, gbc);
        // Show the new frame
        newFrame.setVisible(true);
    }

    // Function to generate the username
    private String generateUsername(String firstName, String lastName) {
        Random rand = new Random();
        int randomNum = rand.nextInt(9000) + 1000;  

        // Username format from hw direction
        String username = firstName.charAt(0) + "" + lastName.charAt(0) + "-" + randomNum;
        return username.toUpperCase(); 
    }
}
