package guiHW2;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class mainInterface extends JFrame {
    final static int FRAME_WIDTH = 300;
    final static int FRAME_HEIGHT = 300;
    static JButton Signup = new JButton("Sign up");
    static JButton Login = new JButton("Log in");
    static JButton Exit = new JButton("Exit");
    static JLabel label = new JLabel("Sign up to be my friend!");
    final static String Welcome = "My Social Network";

    public static void main(String[] args) {
        JFrame frame = new JFrame();
        frame.setSize(FRAME_WIDTH, FRAME_HEIGHT);
        frame.setLocationRelativeTo(null); // Center the frame on the screen
        frame.setLayout(new GridBagLayout());
        frame.setTitle(Welcome);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 50, 10, 50);

        // Style
        label.setFont(new Font("Arial", Font.BOLD, 24));
        label.setHorizontalAlignment(SwingConstants.CENTER);

        Signup.setFont(new Font("Arial", Font.BOLD, 24));
        Login.setFont(new Font("Arial", Font.BOLD, 24));
        Exit.setFont(new Font("Arial", Font.BOLD, 24));

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new GridLayout(4, 1));
        mainPanel.add(label);
        mainPanel.add(Signup);
        mainPanel.add(Login);
        mainPanel.add(Exit);

        // Button listeners
        Signup.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Signup signUp = new Signup();
                signUp.openSignup(); // Open Signup window (assuming it's implemented)
            }
        });

        Login.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Login login = new Login();
                login.displayLoginForm();
            }
        });

        Exit.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });

        frame.add(mainPanel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    // Load the user's profile after successful login
    public void loadProfile(User user) {
        JOptionPane.showMessageDialog(this,
            "Welcome to your profile!\n" +
            "Name: " + user.getFirstName() + " " + user.getLastName() +
            "\nEmail: " + user.getEmail() +
            "\nUsername: " + user.getUsername(),
            "Profile Loaded", JOptionPane.INFORMATION_MESSAGE);
    }
}
