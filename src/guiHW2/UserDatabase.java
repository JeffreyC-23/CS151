package guiHW2;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;

public class UserDatabase {
    private static HashMap<String, User> users = new HashMap<>();

    // Static block to load users from the file at startup
    static {
        try {
            BufferedReader reader = new BufferedReader(new FileReader("src/guiHW2/user.txt"));
            String firstName, lastName, email, username, password;
            while ((firstName = reader.readLine()) != null) {
                lastName = reader.readLine();
                email = reader.readLine();
                username = reader.readLine();
                password = reader.readLine();
                User user = new User(firstName, lastName, email, username, password);
                users.put(username, user);
                reader.readLine();
            }
            reader.close();
        } catch (IOException e) {
            System.err.println("Error reading user file: " + e.getMessage());
        }
    }

    // Check if a user is in the system
    public static boolean userInSystem(String username) {
        return users.containsKey(username);
    }

    // Get user by username
    public static User getUser(String username) {
        return users.get(username);
    }
}
