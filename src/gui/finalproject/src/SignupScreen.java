package gui.finalproject.src;

import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class SignupScreen extends JPanel {

    private cafe mycafe;

    public SignupScreen(JPanel cardPanel, CardLayout cardLayout, cafe mycafe) {
        this.mycafe = mycafe;

        setLayout(new GridLayout(6, 2, 10, 10));

        JTextField firstNameField = new JTextField(20);
        JTextField lastNameField = new JTextField(20);
        JTextField emailField = new JTextField(20);
        JPasswordField passwordField = new JPasswordField(20);
        JComboBox<String> roleComboBox = new JComboBox<>(new String[]{"Admin", "Customer"});

        add(new JLabel("First Name:"));
        add(firstNameField);
        add(new JLabel("Last Name:"));
        add(lastNameField);
        add(new JLabel("Email:"));
        add(emailField);
        add(new JLabel("Password:"));
        add(passwordField);
        add(new JLabel("Role:"));
        add(roleComboBox);

        JButton signUpButton = new JButton("Sign Up");
        JButton cancelButton = new JButton("Cancel");

        add(signUpButton);
        add(cancelButton);

        signUpButton.addActionListener(e -> {
            String firstName = firstNameField.getText();
            String lastName = lastNameField.getText();
            String email = emailField.getText();
            String password = new String(passwordField.getPassword());
            String role = roleComboBox.getSelectedItem().toString();

            String userName = firstName.toLowerCase() + new Random().nextInt(10000);

            try {
                User newUser = role.equals("Admin") ?
                        new Admin(firstName, lastName, email, userName, password, true) :
                        new Customer(firstName, lastName, email, userName, password, true);

                cafe.DB.addUser(newUser);
                JOptionPane.showMessageDialog(this, "User registered successfully! Your username is: " + userName);
                cardLayout.show(cardPanel, "Welcome");
            } catch (CustomExceptions.UserAlreadyExistsException ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        cancelButton.addActionListener(e -> cardLayout.show(cardPanel, "Welcome"));
    }
}
