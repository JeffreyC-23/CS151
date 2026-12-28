package gui.finalproject.src;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import gui.finalproject.src.CustomExceptions.ItemNotAvailableException;

public class Admin implements User, Serializable {
	private static final long serialVersionUID = 1L;
	
	private String firstName;
    private String lastName;
    private String email;
    private String userName;
    private String password;
    private boolean isActive;
    private List<String> orderedItems;
    private static final int MAX_ORDER_LIMIT = 10;

    // Constructor to initialize a Admin object 
    public Admin(String firstName, String lastName, String email, String userName, String password, boolean isActive) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.userName = userName;
        this.password = password;
        this.isActive = isActive;
        this.orderedItems = new ArrayList<>();
    }
    
    public void activateUser(String userName) {
        User user = cafe.DB.getUsers().get(userName);
        if (user == null) {
            System.out.println("User not found!");
            return;
        }
        user.setActive(true);
        System.out.println(userName + " has been activated.");
    }

    public void deactivateUser(String userName) {
        User user = cafe.DB.getUsers().get(userName);
        if (user == null) {
            System.out.println("User not found!");
            return;
        }
        user.setActive(false);
        System.out.println(userName + " has been deactivated.");
    }

    public void addMenuItem(MenuItem item) {
        try {
            cafe.DB.addMenuItem(item);
            System.out.println("Menu item added: " + item.getTitle());
        } catch (CustomExceptions.ItemAlreadyExistsException e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public int compareTo(User o) {
        return this.userName.compareTo(o.getUserName());
    }

    @Override
    public String getFirstName() {
        return firstName;
    }

    @Override
    public String getLastName() {
        return lastName;
    }

    @Override
    public String getEmail() {
        return email;
    }

    @Override
    public String getUserName() {
        return userName;
    }

    @Override
    public String getPassword() {
        return password;
    }

    @Override
    public boolean isActive() {
        return isActive;
    }

    @Override
    public List<String> getOrderedItems() {
        return orderedItems;
    }

    @Override
    public String getRole() {
        return "Admin";
    }

    @Override
    public void orderItems(MenuItem item) throws ItemNotAvailableException {
        if (!item.isAvailable()) {
            throw new ItemNotAvailableException("Item is not available: " + item.getTitle());
        }

        if (orderedItems.size() >= MAX_ORDER_LIMIT) {
            System.out.println("Maximum order limit reached!");
            return;
        }

        orderedItems.add(item.getItemID());
        item.setCount(item.getCount() - 1);
        System.out.println("Item ordered: " + item.getTitle());
    }

    @Override
    public void setActive(boolean active) {
        this.isActive = active;
    }

    @Override
    public void setOrderedItems(List<String> orderedItems) {
        this.orderedItems = orderedItems;
    }

    @Override
    public void setUserName(String userName) {
        this.userName = userName;
    }

    @Override
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    @Override
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    @Override
    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public void setPassword(String password) {
        this.password = password;
    }

    
    @Override
    public void cancelItem(MenuItem item) {
        if (orderedItems.remove(item.getItemID())) {
            item.setCount(item.getCount() + 1);
            System.out.println("Item removed from order: " + item.getTitle());
        } else {
            System.out.println("Item not found in the order: " + item.getTitle());
        }
    }

    @Override
    public boolean canPlace() {
        return orderedItems.size() < MAX_ORDER_LIMIT;
    }

    @Override
    public String getDetails() {
        return String.format("Admin: %s %s, Email: %s, Username: %s, Active: %b", 
                             firstName, lastName, email, userName, isActive);
    }

    @Override
    public String toDataString() {
        return String.format("Admin;%s;%s;%s;%s;%s;%b;%s",
                             firstName, lastName, email, userName, password, isActive,
                             String.join(",", orderedItems));
    }
    private static Admin loggedInAdmin;

    public static Admin getLoggedInAdmin() {
        if (loggedInAdmin == null) {
            throw new IllegalStateException("No admin is currently logged in.");
        }
        return loggedInAdmin;
    }

    public static void setLoggedInAdmin(Admin admin) {
        loggedInAdmin = admin;
    }

}
