package gui.finalproject.src;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Map;

public class LoginScreen extends JPanel {

    private Map<String, User> users; // List of users passed from the main application
    private JTextField usernameField = new JTextField(20);
    private JPasswordField passwordField = new JPasswordField(20);
    private JLabel errorLabel;

    public LoginScreen(JPanel cardPanel, CardLayout cardLayout, Map<String, User> users) {
        this.users = users;

        setLayout(new BorderLayout());
        initializeComponents(cardPanel, cardLayout);
    }

    private void initializeComponents(JPanel cardPanel, CardLayout cardLayout) {
        // Main panel for the form
        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        GridBagConstraints gbc = new GridBagConstraints();

        // Set general constraints
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridwidth = GridBagConstraints.REMAINDER;

        // Username section
        JLabel usernameLabel = new JLabel("Username:");
        usernameLabel.setFont(new Font("Arial", Font.PLAIN, 18));
        usernameField = new JTextField();
        usernameField.setPreferredSize(new Dimension(200, 40)); // Enlarged size
        usernameField.setFont(new Font("Arial", Font.PLAIN, 14));

        gbc.anchor = GridBagConstraints.WEST;
        mainPanel.add(usernameLabel, gbc);
        mainPanel.add(usernameField, gbc);

        // Password section
        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setFont(new Font("Arial", Font.PLAIN, 18));
        passwordField = new JPasswordField();
        passwordField.setPreferredSize(new Dimension(200, 40)); // Enlarged size
        passwordField.setFont(new Font("Arial", Font.PLAIN, 14));

        mainPanel.add(passwordLabel, gbc);
        mainPanel.add(passwordField, gbc);

        // Buttons section
        JPanel buttonPanel = new JPanel(new GridBagLayout());
        JButton loginButton = new JButton("Login");
        JButton cancelButton = new JButton("Cancel");

        loginButton.setFont(new Font("Arial", Font.BOLD, 14));
        cancelButton.setFont(new Font("Arial", Font.BOLD, 14));
        loginButton.setPreferredSize(new Dimension(100, 40)); // Same size for both buttons
        cancelButton.setPreferredSize(new Dimension(100, 40));

        // Add buttons to buttonPanel
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.gridwidth = 1;
        buttonPanel.add(loginButton, gbc);
        buttonPanel.add(Box.createHorizontalStrut(20)); // Space between buttons
        buttonPanel.add(cancelButton, gbc);

        // Add error label for feedback
        errorLabel = new JLabel(" ");
        errorLabel.setForeground(Color.RED);
        errorLabel.setFont(new Font("Arial", Font.PLAIN, 16));

        gbc.gridwidth = GridBagConstraints.REMAINDER;
        mainPanel.add(errorLabel, gbc);
        mainPanel.add(buttonPanel, gbc);

        // Add mainPanel to LoginScreen
        add(mainPanel, BorderLayout.CENTER);

        // Add action listeners
        loginButton.addActionListener(new LoginAction(cardPanel, cardLayout));
        cancelButton.addActionListener(e -> cardLayout.show(cardPanel, "Welcome"));
    }

    private class LoginAction implements ActionListener {
        private JPanel cardPanel;
        private CardLayout cardLayout;

        public LoginAction(JPanel cardPanel, CardLayout cardLayout) {
            this.cardPanel = cardPanel;
            this.cardLayout = cardLayout;
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            String username = usernameField.getText().trim();
            String password = new String(passwordField.getPassword());

            if (username.isEmpty() || password.isEmpty()) {
                errorLabel.setText("Username and password cannot be empty.");
                return;
            }

            User user = users.get(username);
            if (user == null) {
                errorLabel.setText("User not found.");
                return;
            }

            if (!user.getPassword().equals(password)) {
                errorLabel.setText("Invalid username or password.");
                return;
            }

            if (!user.isActive()) {
                errorLabel.setText("Your account is inactive. Contact admin.");
                return;
            }

            // Login successful
            JOptionPane.showMessageDialog(LoginScreen.this,
                    "Welcome, " + user.getFirstName() + "!",
                    "Login Successful", JOptionPane.INFORMATION_MESSAGE);

            String role = user.getRole();
            if (role.equalsIgnoreCase("Admin")) {
                // Update the AdminDashboard with the logged-in admin
                Component[] components = cardPanel.getComponents();
                for (Component component : components) {
                    if (component instanceof AdminDashboard) {
                        AdminDashboard adminDashboard = (AdminDashboard) component;
                        adminDashboard.updateAdmin(user); // Update the admin object
                        break;
                    }
                }

                // Navigate to AdminDashboard
                cardLayout.show(cardPanel, "AdminDashboard");
            } else if (role.equalsIgnoreCase("Customer")) {
                // Navigate to CustomerDashboard
                cardLayout.show(cardPanel, "CustomerDashboard");
            } else {
                errorLabel.setText("Unknown role for the user.");
            }
        }
    }
}
