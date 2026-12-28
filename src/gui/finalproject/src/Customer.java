package gui.finalproject.src;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import gui.finalproject.src.CustomExceptions.ItemNotAvailableException;

public class Customer implements User, Serializable {
    private static final long serialVersionUID = 1L;

    private String firstName;
    private String lastName;
    private String email;
    private String userName;
    private String password;
    private boolean isActive;
    private List<String> orderedItems;
    private static final int MAX_ORDER_LIMIT = 10;

    // Constructor
    public Customer(String firstName, String lastName, String email, String userName, String password, boolean isActive) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.userName = userName;
        this.password = password;
        this.isActive = isActive;
        this.orderedItems = new ArrayList<>();
    }

    // Place an order
    public void placeOrder(String itemID) {
        MenuItem item = cafe.DB.getMenuItem(itemID); // Fetch menu item from cafe database
        if (item == null || !item.isAvailable()) {
            System.out.println("Item not available!");
            return;
        }

        if (orderedItems.size() < MAX_ORDER_LIMIT) {
            orderedItems.add(itemID);
            item.decrementCount(); // Decrease the count of the item
            System.out.println("Item ordered: " + item.getTitle());
        } else {
            System.out.println("Order limit reached!");
        }
    }

    // Cancel an order
    public void cancelOrder(String itemID) {
        if (orderedItems.remove(itemID)) {
            MenuItem item = cafe.DB.getMenuItem(itemID); // Fetch menu item from cafe database
            if (item != null) {
                item.incrementCount(); // Increase the count of the item
            }
            System.out.println("Item removed from order: " + itemID);
        } else {
            System.out.println("Item not found in your order!");
        }
    }

    // Compare by username
    @Override
    public int compareTo(User o) {
        return this.userName.compareTo(o.getUserName());
    }

    // Getters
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
        return new ArrayList<>(orderedItems); // Return a copy to avoid external modification
    }

    @Override
    public String getRole() {
        return "Customer";
    }

    // Place an order directly using a MenuItem
    @Override
    public void orderItems(MenuItem item) throws ItemNotAvailableException {
        if (!item.isAvailable()) {
            throw new ItemNotAvailableException("Item is not available: " + item.getTitle());
        }

        if (orderedItems.size() >= MAX_ORDER_LIMIT) {
            throw new IllegalStateException("Order limit reached!");
        }

        orderedItems.add(item.getItemID());
        item.decrementCount();
        System.out.println("Ordered item: " + item.getTitle());
    }

    // Setters
    @Override
    public void setActive(boolean active) {
        this.isActive = active;
    }

    @Override
    public void setOrderedItems(List<String> orderedItems) {
        this.orderedItems = new ArrayList<>(orderedItems); // Store a copy to ensure data integrity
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

    // Cancel a specific menu item
    @Override
    public void cancelItem(MenuItem item) {
        if (orderedItems.remove(item.getItemID())) {
            item.incrementCount();
            System.out.println("Canceled item: " + item.getTitle());
        } else {
            System.out.println("Item not found in the order: " + item.getTitle());
        }
    }

    // Check if the user can place more orders
    @Override
    public boolean canPlace() {
        return orderedItems.size() < MAX_ORDER_LIMIT;
    }

    // Get user details
    @Override
    public String getDetails() {
        return String.format("Customer: %s %s, Email: %s, Username: %s, Active: %b", 
                             firstName, lastName, email, userName, isActive);
    }

    // Convert to data string for persistence
    @Override
    public String toDataString() {
        return String.format("Customer;%s;%s;%s;%s;%s;%b;%s",
                             firstName, lastName, email, userName, password, isActive,
                             String.join(",", orderedItems));
    }
}
