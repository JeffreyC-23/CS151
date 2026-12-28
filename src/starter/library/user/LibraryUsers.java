package starter.library.user;

import javax.swing.*;
import java.awt.*;
import java.util.*;
import java.io.*;
import java.io.IOException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class LibraryUsers implements Iterable<User> {
	ArrayList<User> m_users = new ArrayList<User>();
	HashMap<String, Comparator<User>> m_comparator = new HashMap<>();;
	
	
	public LibraryUsers() {
	}

	public LibraryUsers(String fn) {
		m_users = loadUsersFromTextFile(fn);
		m_comparator.put("First Name", Comparator.comparing(User::getFirstName));
		m_comparator.put("Last Name", Comparator.comparing(User::getLastName));
		m_comparator.put("Email", Comparator.comparing(User::getEmail));
		m_comparator.put("ID", Comparator.comparing(User::getId));
	}

	public ArrayList<User> users() {
		return m_users;
	}

	public void sort(String field, boolean descending) {
		// xxx your codes
		// xxx use Objects of Comparator<User>

		// xxx Comparator<User> compare = ...
		// xxx Collections.sort ( m_users, compare );
		Comparator<User> compare = m_comparator.get(field);
		if (compare != null) {
			if (descending) {
				compare = compare.reversed();
			}
			//System.out.println(field + " " + descending); DEBUGGING
			
			Collections.sort(m_users, compare);
			//System.out.println(m_users); DEBUGGING
		} else {
			System.out.println("Invalid sort field: " + field);
		}
	}

	@Override
	public Iterator<User> iterator() {
		return m_users.iterator();
	}

	public ArrayList<User> extract(Pattern pattern, String field) {
		// xxx extract users that matches the pattern
		ArrayList<User> ans = new ArrayList<>();
		for (User u : m_users) {
			String name = u.toString();
			if (field.equals(UserFields.FIRST_NAME.toString())) {
				name = u.getFirstName();
			} else if (field.equals(UserFields.LAST_NAME.toString())) {
				name = u.getLastName();
			} else if (field.equals(UserFields.ID.toString())) {
				name = "" + u.getId();
			} else if (field.equals(UserFields.EMAIL.toString())) {
				name = "" + u.getEmail();
			}

			// xxx your codes
			Matcher matcher = pattern.matcher(name);
			if (matcher.find()) {
				ans.add(u);
			}
		}
		return ans;
	}

	public Iterator<User> iterator(Pattern pattern, String field) {
		return extract(pattern, field).iterator();
	}

	public void saveUsers(ArrayList<User> users, String filename) {
		try {
			// Saving of users in a file
			FileOutputStream file = new FileOutputStream(filename);
			ObjectOutputStream out = new ObjectOutputStream(file);
			// Method for serialization of users
			out.writeObject(m_users);
			// System.out.println (m_users);

			out.close();
			file.close();

			System.out.println("Users database has been updated!!!");

		} catch (IOException ex) {
			System.out.println(ex.getClass().getName() + " 1 is caught");
		}
	}

	public ArrayList<User> loadUsers(String filename) {
		try {
			// Reading the users from a file
			FileInputStream file = new FileInputStream(filename);
			ObjectInputStream in = new ObjectInputStream(file);

			// Method for deserialization of object
			m_users = (ArrayList<User>) in.readObject();

			System.out.println(m_users);

			in.close();
			file.close();

			int n = m_users.size();
			System.out.println("User dataBase is being loaded with " + n + " users.");
		} catch (Exception ex) {
			System.out.println(ex.getClass().getName() + " 2 is caught");
		}
		return m_users;
	}

	// load users from backend database file

	private User foo(Scanner fileInput, String temp) {
		User newUser = new User(); // create a new user object
		Boolean b = temp.equals("active");
		newUser.setActive(b); // set the first thing read in to firstName
		newUser.setFirstName(fileInput.nextLine()); // set the first thing read in to firstName
		newUser.setLastName(fileInput.nextLine()); // files reads line by line, so do .nextLine
		newUser.setEmail(fileInput.nextLine());
		newUser.setPassword(fileInput.nextLine());
		newUser.setLibraryCardNum(fileInput.nextLine());

		// if there is next line, it is checkout book isbn
		while (fileInput.hasNextLine()) {
			try {
				String tempLine = fileInput.nextLine(); // first thing we read from txt
				if (tempLine.trim().length() == 0) { // break when no more lines to read
					break;
				}
			} catch (Exception ex) {
				System.out.println(ex.getMessage());
			}
		}
		// System.out.println ( newUser );
		return newUser;
	}

	public ArrayList<User> loadUsersFromTextFile(String filename) {
		try {
			File file = new File("src/starter/library/user/Users.txt");
			Scanner fileInput = new Scanner(file);
			while (fileInput.hasNextLine()) {
				String temp = fileInput.nextLine();
				if (temp.trim().length() > 0) {
					User newUser = foo(fileInput, temp);
					m_users.add(newUser);
				}
			}
			fileInput.close();

		} catch (IOException ex) {
			System.out.println(ex.getMessage());
			System.out.println("Current directory: " + new File(".").getAbsolutePath());
		}
		return m_users;

	}

}
