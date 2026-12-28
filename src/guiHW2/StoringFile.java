package guiHW2;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class StoringFile {
	 

	public void saveUserInfo(String fName, String lName, String em, String username, String password) {
		  // Format the information with each entry on a new line
        String userInfo = fName + "\n" + lName + "\n" + em + "\n" + username + "\n" + password + "\n";

        try (BufferedWriter writer = new BufferedWriter(new FileWriter("src/guiHW2/user.txt", true))) { // Open in append mode
            writer.write(userInfo); // Write user info
            writer.newLine(); // Add an extra new line for separation
        } catch (IOException e) {
            e.printStackTrace(); // Handle potential IO exceptions
        }
		
	}
}
