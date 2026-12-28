package gui.finalproject.src;

import javax.swing.*;
import java.awt.*;

public class WelcomeScreen extends JPanel {

    public WelcomeScreen(JPanel cardPanel, CardLayout cardLayout) {
        setLayout(new BorderLayout());

        // Load Background Image
        ImageIcon img = new ImageIcon("src/gui/finalproject/src/resources/diner.jpg");
        Image bg = img.getImage();
        Image temp_img = bg.getScaledInstance(900, 500, Image.SCALE_SMOOTH);
        img = new ImageIcon(temp_img);
        JLabel backgroundLabel = new JLabel(img, JLabel.CENTER);
        backgroundLabel.setLayout(new BorderLayout());
        add(backgroundLabel);

        // Title Label
        JLabel titleLabel = new JLabel("Welcome to J&A Diner Co.!", JLabel.CENTER);
        titleLabel.setFont(new Font("Serif", Font.BOLD, 24));
        titleLabel.setForeground(Color.BLACK); // Ensure contrast with background
        titleLabel.setOpaque(false);

        // Button Panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS));
        buttonPanel.setOpaque(false); // Make the panel transparent

        // Buttons
        Font buttonFont = new Font("Monospaced", Font.BOLD, 20);
        JButton loginButton = new JButton("Login");
        loginButton.setFont(buttonFont);
        JButton signUpButton = new JButton("Sign Up");
        signUpButton.setFont(buttonFont);
        JButton exitButton = new JButton("Exit");
        exitButton
        .setFont(buttonFont);

     // Set button size
        Dimension buttonSize = new Dimension(150, 55); // Customize dimensions
        loginButton.setPreferredSize(buttonSize);
        loginButton.setMaximumSize(buttonSize);
        loginButton.setMinimumSize(buttonSize);

        signUpButton.setPreferredSize(buttonSize);
        signUpButton.setMaximumSize(buttonSize);
        signUpButton.setMinimumSize(buttonSize);

        exitButton.setPreferredSize(buttonSize);
        exitButton.setMaximumSize(buttonSize);
        exitButton.setMinimumSize(buttonSize);

        // Add action listeners
        loginButton.addActionListener(e -> cardLayout.show(cardPanel, "Login"));
        signUpButton.addActionListener(e -> cardLayout.show(cardPanel, "Signup"));
        exitButton.addActionListener(e -> System.exit(0));

        // Label above the "Sign Up" button
        JLabel newUserLabel = new JLabel("Not a user? Sign up here!", JLabel.CENTER);
        newUserLabel.setForeground(Color.BLACK);
        newUserLabel.setFont(new Font("Serif", Font.BOLD, 20));

        // Center-align buttons and label
        buttonPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        loginButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        exitButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        newUserLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        signUpButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Add components to the button panel
        buttonPanel.add(Box.createVerticalStrut(20)); // Add space
        buttonPanel.add(loginButton);
        buttonPanel.add(Box.createVerticalStrut(20)); // Add space between buttons
        buttonPanel.add(exitButton);
        buttonPanel.add(Box.createVerticalStrut(60)); // Add space
        buttonPanel.add(newUserLabel);
        buttonPanel.add(Box.createVerticalStrut(10)); // Add space
        buttonPanel.add(signUpButton);

        // Add components to the background label
        backgroundLabel.add(titleLabel, BorderLayout.NORTH);
        backgroundLabel.add(buttonPanel, BorderLayout.CENTER);
    }
}