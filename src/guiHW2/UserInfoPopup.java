package guiHW2;
import javax.swing.*;
import java.awt.*;

public class UserInfoPopup {
    public static void displayUserInfo(User user) {
        JFrame frame = new JFrame("User Information");
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new GridBagLayout());
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gbc.fill =      GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 50, 10, 50);

        // Display user details
        JLabel firstNameLabel = new JLabel("First Name: " + user.getFirstName());
        JLabel lastNameLabel = new JLabel("Last Name: " + user.getLastName());
        JLabel emailLabel = new JLabel("Email: " + user.getEmail());
        JLabel passwordLabel = new JLabel("Password: " + user.getPassword());

        // Add labels to frame
        frame.add(firstNameLabel, gbc);
        frame.add(lastNameLabel, gbc);
        frame.add(emailLabel, gbc);
        frame.add(passwordLabel, gbc);

        frame.setVisible(true);
    }
}