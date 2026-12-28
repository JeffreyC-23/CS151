package gui.finalproject.src;

import java.io.*;
import java.util.*;

public enum cafe {
    DB; // singleton design

    private List<MenuItem> menu;
    private Map<String, User> users;

    private cafe() { // must be private
        menu = new ArrayList<>();
        users = new HashMap<>();
    }

    public void addMenuItem(MenuItem item) throws CustomExceptions.ItemAlreadyExistsException {
        for (MenuItem existingItem : menu) {
            if (existingItem.getItemID().equals(item.getItemID())) {
                throw new CustomExceptions.ItemAlreadyExistsException("Item with ID " + item.getItemID() + " already exists!");
            }
        }
        menu.add(item);
        saveData();
    }
    
    public boolean removeMenuItem(String itemID) {
    	boolean removed = menu.removeIf(item -> item.getItemID().equals(itemID));

        if (removed) {
            saveData(); 
        }

        return removed;
    }

    public void addUser(User user) throws CustomExceptions.UserAlreadyExistsException {
        if (users.containsKey(user.getUserName())) {
            throw new CustomExceptions.UserAlreadyExistsException("User already exists with username: " + user.getUserName());
        }
        users.put(user.getUserName(), user);
        saveData();
    }

    void saveData() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("src/gui/finalproject/src/resources/cafeData.txt"))) {
            // Write menu items
            writer.write("Menu:\n");
            for (MenuItem item : menu) {
                writer.write(item.toDataString() + "\n");
            }

            // Write user data
            writer.write("Users:\n");
            for (User user : users.values()) {
                writer.write(user.toDataString() + "\n");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    public Map<String, User> getUsers() {
        return users;
    }

    public List<MenuItem> getMenu() {
        return menu;
    }

    public MenuItem getMenuItem(String itemID) {
        for (MenuItem item : menu) {
            if (item.getItemID().equals(itemID)) {
                return item;
            }
        }
        return null; // Return null if no item is found
    }

    // New method to load data from the file
    public void loadDataFromFile(String filePath) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            boolean readingMenu = false;
            boolean readingUsers = false;

            while ((line = reader.readLine()) != null) {
                line = line.trim();

                if (line.equals("Menu:")) {
                    readingMenu = true;
                    readingUsers = false;
                    continue;
                } else if (line.equals("Users:")) {
                    readingUsers = true;
                    readingMenu = false;
                    continue;
                }

                if (readingMenu && !line.isEmpty()) {
                    MenuItem item = parseMenuItem(line);
                    menu.add(item);
                } else if (readingUsers && !line.isEmpty()) {
                    User user = parseUser(line);
                    users.put(user.getUserName(), user);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }



    // Helper method to parse menu items
    private MenuItem parseMenuItem(String line) {
        String[] parts = line.split(";");
        String menuType = parts[0];
        String title = parts[1];
        String itemID = parts[2];
        String description = parts[3];
        float price = Float.parseFloat(parts[4]);
        int count = Integer.parseInt(parts[5]);
        boolean current = Boolean.parseBoolean(parts[6]);

        if (menuType.equals("Diner")) {
            return new DinerMenuItem(title, itemID, description, price, count, current);
        } else if (menuType.equals("Pancake")) {
            return new PancakeMenuItem(title, itemID, description, price, count, current);
        } else {
            throw new IllegalArgumentException("Unknown menu type: " + menuType);
        }
    }

    private User parseUser(String line) {
        String[] parts = line.split(";");
        String role = parts[0];
        String firstName = parts[1];
        String lastName = parts[2];
        String email = parts[3];
        String userName = parts[4];
        String password = parts[5];
        boolean isActive = Boolean.parseBoolean(parts[6]);
        String orderedItems = parts.length > 7 ? parts[7] : null;

        if (role.equals("Admin")) {
            return new Admin(firstName, lastName, email, userName, password, isActive);
        } else if (role.equals("Customer")) {
            Customer customer = new Customer(firstName, lastName, email, userName, password, isActive);
            if (orderedItems != null && !orderedItems.isEmpty()) {
                customer.setOrderedItems(List.of(orderedItems.split(",")));
            }
            return customer;
        } else {
            throw new IllegalArgumentException("Unknown user role: " + role);
        }
    }

}
