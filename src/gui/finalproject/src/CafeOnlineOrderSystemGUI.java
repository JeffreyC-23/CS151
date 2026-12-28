package gui.finalproject.src;

import javax.swing.*;
import java.awt.*;

public class CafeOnlineOrderSystemGUI extends JFrame {

    public CafeOnlineOrderSystemGUI() {
        // Set up the frame
        setTitle("Pancake Diner Co.");
        setSize(900, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Load data from the file
        cafe.DB.loadDataFromFile("src/gui/finalproject/src/resources/cafeData.txt");

        // Create CardLayout and the panel it manages
        CardLayout cardLayout = new CardLayout();
        JPanel cardPanel = new JPanel(cardLayout);

        // Retrieve admin and customer users from the database
        User admin = cafe.DB.getUsers().values().stream()
                .filter(user -> user.getRole().equalsIgnoreCase("Admin"))
                .findFirst()
                .orElse(null);

        User customer = cafe.DB.getUsers().values().stream()
                .filter(user -> user.getRole().equalsIgnoreCase("Customer"))
                .findFirst()
                .orElse(null);

        // Add all screens to the cardPanel
        cardPanel.add(new WelcomeScreen(cardPanel, cardLayout), "Welcome");

        
        cardPanel.add(new LoginScreen(cardPanel, cardLayout, cafe.DB.getUsers()), "Login");

        
        cardPanel.add(new SignupScreen(cardPanel, cardLayout, cafe.DB), "Signup");

        if (admin != null) {
            
            cardPanel.add(new AdminDashboard(cardPanel, cardLayout, admin), "AdminDashboard");

            
            cardPanel.add(new MenuManagementScreen((Admin) admin, cardLayout, cardPanel), "MenuManagementScreen");
        } else {
            System.out.println("No admin user found.");
        }

        if (customer != null) {
           
            cardPanel.add(new CustomerDashboard( cardPanel, cardLayout, customer), "CustomerDashboard");
        } else {
            System.out.println("No customer user found.");
        }

        // Add the cardPanel to the frame and show the welcome screen
        setLayout(new BorderLayout());
        add(cardPanel, BorderLayout.CENTER);
        cardLayout.show(cardPanel, "Welcome");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CafeOnlineOrderSystemGUI().setVisible(true));
    }
}
