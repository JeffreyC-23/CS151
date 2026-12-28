package gui.finalproject.src;

import javax.swing.*;
import java.awt.*;

public class AdminDashboard extends JPanel {

    private User admin;
    private JPanel cardPanel;
    private CardLayout cardLayout;
    private JLabel welcomeLabel;

    public AdminDashboard(JPanel cardPanel, CardLayout cardLayout, User admin) {
        this.cardPanel = cardPanel;
        this.cardLayout = cardLayout;
        this.admin = admin;

        if (!(admin instanceof Admin)) {
            JOptionPane.showMessageDialog(this, "Invalid Admin user!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        setLayout(new BorderLayout());

        // Welcome message
        welcomeLabel = new JLabel("Welcome " + admin.getFirstName() + "!", JLabel.CENTER);
        welcomeLabel.setFont(new Font("ROBOTIC", Font.BOLD, 60));
        add(welcomeLabel, BorderLayout.NORTH);

        // Manage Customers Button
        JButton manageCustomersButton = new JButton("Manage Customers");
        manageCustomersButton.setFont(new Font("Arial", Font.PLAIN, 18));
        manageCustomersButton.addActionListener(e -> switchToCustomerManagementScreen());

        // Manage Menu Button
        JButton manageMenuButton = new JButton("Manage Menu");
        manageMenuButton.setFont(new Font("Arial", Font.PLAIN, 18));
        manageMenuButton.addActionListener(e -> openManageMenuPanel());

        // Back to Welcome Screen Button
        JButton backButton = new JButton("Log in as Customer");
        backButton.setFont(new Font("Arial", Font.PLAIN, 18));
        backButton.addActionListener(e -> logInAsCustomer());

        // Button Panel
        JPanel buttonPanel = new JPanel(new GridLayout(3, 1, 10, 10));
        buttonPanel.add(manageCustomersButton);
        buttonPanel.add(manageMenuButton);
        buttonPanel.add(backButton);

        // Center the button panel
        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.add(buttonPanel);
        add(centerPanel, BorderLayout.CENTER);
    }

    public void updateAdmin(User newAdmin) {
        this.admin = newAdmin;
        welcomeLabel.setText("Welcome " + newAdmin.getFirstName() + "!");
        welcomeLabel.revalidate();
        welcomeLabel.repaint();
    }

    private void switchToCustomerManagementScreen() {
        
        cardPanel.add("CustomerManagementScreen", new CustomerManagementScreen((Admin) admin));
        cardLayout.show(cardPanel, "CustomerManagementScreen");
    }

    private void openManageMenuPanel() {
    	cardPanel.add("MenuManagementScreen", new MenuManagementScreen((Admin) admin, cardLayout, cardPanel));
    	cardLayout.show(cardPanel, "MenuManagementScreen");
    }
    
    private void logInAsCustomer() {
        // Retrieve a customer account
        User customer = cafe.DB.getUsers().values().stream()
                .filter(user -> user.getRole().equalsIgnoreCase("Customer") && user.isActive())
                .findFirst()
                .orElse(null);

        if (customer == null) {
            JOptionPane.showMessageDialog(this, "No active customer account found.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Show Customer Dashboard
        cardPanel.add("CustomerDashboard", new CustomerDashboard(cardPanel, cardLayout, customer));
        cardLayout.show(cardPanel, "CustomerDashboard");

        JOptionPane.showMessageDialog(this, "You are now logged in as Customer: " + admin.getFirstName(), 
                                      "Switched to Customer", JOptionPane.INFORMATION_MESSAGE);
    }
}
