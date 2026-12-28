package gui.finalproject.src;

import javax.swing.border.Border;
import javax.swing.BorderFactory;
import java.awt.*;
import java.util.Random;

public class Utils {

    /**
     * Creates a border with a specified title.
     *
     * @param title The title for the border.
     * @return A titled border.
     */
    public static Border createTitledBorder(String title) {
        return BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.BLACK, 2), title);
    }

    /**
     * Generates a random username based on a first name.
     *
     * @param firstName The user's first name.
     * @return A random username.
     */
    public static String generateRandomUsername(String firstName) {
        Random random = new Random();
        return firstName.toLowerCase() + random.nextInt(10000);
    }

    /**
     * Validates if the given email is in a proper format.
     *
     * @param email The email address to validate.
     * @return True if the email is valid, otherwise false.
     */
    public static boolean isValidEmail(String email) {
        String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";
        return email.matches(emailRegex);
    }

    /**
     * Validates if the password meets the required complexity.
     *
     * @param password The password to validate.
     * @return True if the password is valid, otherwise false.
     */
    public static boolean isValidPassword(String password) {
        // At least 8 characters, one uppercase, one lowercase, one digit, and one special character
        String passwordRegex = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&#])[A-Za-z\\d@$!%*?&#]{8,}$";
        return password.matches(passwordRegex);
    }

    /**
     * Displays an error dialog with a custom message.
     *
     * @param parentComponent The parent component for the dialog.
     * @param message          The error message to display.
     */
    public static void showErrorDialog(Component parentComponent, String message) {
        Toolkit.getDefaultToolkit().beep();
        javax.swing.JOptionPane.showMessageDialog(parentComponent, message, "Error", javax.swing.JOptionPane.ERROR_MESSAGE);
    }

    /**
     * Displays an information dialog with a custom message.
     *
     * @param parentComponent The parent component for the dialog.
     * @param message          The information message to display.
     */
    public static void showInfoDialog(Component parentComponent, String message) {
        javax.swing.JOptionPane.showMessageDialog(parentComponent, message, "Information", javax.swing.JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * Centers a JFrame or JDialog on the screen.
     *
     * @param window The window to center.
     */
    public static void centerWindow(Window window) {
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        Dimension windowSize = window.getSize();
        int x = (screenSize.width - windowSize.width) / 2;
        int y = (screenSize.height - windowSize.height) / 2;
        window.setLocation(x, y);
    }
}
