package gui.finalproject.src;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class CustomerManagementScreen extends JPanel {

    private Admin admin;

    public CustomerManagementScreen(Admin admin) {
        this.admin = admin;
        setLayout(new BorderLayout());

        // Tables for Active and Inactive Customers
        JTable activeTable = createCustomerTable(true);
        JTable inactiveTable = createCustomerTable(false);

        // Buttons for Activate/Deactivate Actions
        JPanel actionButtonPanel = new JPanel(new GridLayout(1, 2, 10, 10));
        JButton activateButton = new JButton("Activate");
        activateButton.addActionListener(e -> handleUserActivation(inactiveTable, activeTable));
        JButton deactivateButton = new JButton("Deactivate");
        deactivateButton.addActionListener(e -> handleUserDeactivation(activeTable, inactiveTable));
        actionButtonPanel.add(activateButton);
        actionButtonPanel.add(deactivateButton);

        // Customer Action Buttons (Add/Edit/Delete)
        JPanel customerButtonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JButton addButton = new JButton("Add Customer");
        addButton.addActionListener(e -> handleAddCustomer(admin, activeTable, inactiveTable));
        JButton editButton = new JButton("Edit Customer");
        editButton.addActionListener(e -> handleEditCustomer(admin, activeTable, inactiveTable));
        JButton deleteButton = new JButton("Delete Customer");
        deleteButton.addActionListener(e -> handleDeleteCustomer(admin, activeTable, inactiveTable));

        customerButtonPanel.add(addButton);
        customerButtonPanel.add(editButton);
        customerButtonPanel.add(deleteButton);

        // User Info Panel (Top-right corner)
        JPanel userInfoPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JLabel adminInfoLabel = new JLabel(admin.getFirstName() + " " + admin.getLastName() + ": " + admin.getUserName());
        JButton logoutButton = new JButton("Log Out");
        logoutButton.addActionListener(e -> System.exit(0)); // Exit the application
        userInfoPanel.add(adminInfoLabel);
        userInfoPanel.add(logoutButton);

        // Sort Options Panel
        JPanel sortOptionsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JComboBox<String> sortByComboBox = new JComboBox<>(new String[]{"First Name", "Last Name"});
        JComboBox<String> sortOrderComboBox = new JComboBox<>(new String[]{"Ascending", "Descending"});
        JButton sortButton = new JButton("Sort");

        sortOptionsPanel.add(new JLabel("Sort By:"));
        sortOptionsPanel.add(sortByComboBox);
        sortOptionsPanel.add(new JLabel("Sort Order:"));
        sortOptionsPanel.add(sortOrderComboBox);
        sortOptionsPanel.add(sortButton);

        sortButton.addActionListener(e -> {
            String sortBy = (String) sortByComboBox.getSelectedItem();
            String sortOrder = (String) sortOrderComboBox.getSelectedItem();
            refreshTablesWithSorting(admin, activeTable, inactiveTable, sortBy, sortOrder);
        });

        // Combined Button Panel
        JPanel combinedButtonPanel = new JPanel(new BorderLayout());
        combinedButtonPanel.add(customerButtonPanel, BorderLayout.NORTH); // Add/Edit/Delete Buttons at the top
        combinedButtonPanel.add(actionButtonPanel, BorderLayout.CENTER); // Add/Edit/Delete Buttons at the top
        combinedButtonPanel.add(sortOptionsPanel, BorderLayout.SOUTH);    // Sort Options at the bottom

        JPanel userPanels = createUserPanels(activeTable, inactiveTable);

        // Layout Configuration
        add(userInfoPanel, BorderLayout.NORTH);      // Top-right admin info and logout button
        add(userPanels, BorderLayout.CENTER);        // Center: Customer Tables
        add(combinedButtonPanel, BorderLayout.SOUTH); // Bottom: Combined Button Panel (Customer Actions + Sort Options)
 
    }
    
    private JPanel createUserPanels(JTable activeTable, JTable inactiveTable) {
        JPanel activePanel = new JPanel(new BorderLayout());
        JPanel inactivePanel = new JPanel(new BorderLayout());

        activePanel.setBorder(BorderFactory.createTitledBorder("Cafe Active Customers"));
        inactivePanel.setBorder(BorderFactory.createTitledBorder("Cafe Inactive Customers"));

        activePanel.add(new JScrollPane(activeTable), BorderLayout.CENTER);
        inactivePanel.add(new JScrollPane(inactiveTable), BorderLayout.CENTER);

        JPanel userPanels = new JPanel(new GridLayout(1, 2, 10, 10));
        userPanels.add(activePanel);
        userPanels.add(inactivePanel);

        return userPanels;
    }

    private JTable createCustomerTable(boolean isActive) {
        String[] columnNames = {"First Name", "Last Name", "Username"};
        List<User> customers = cafe.DB.getUsers().values().stream()
                .filter(user -> user.getRole().equalsIgnoreCase("Customer") && user.isActive() == isActive)
                .collect(Collectors.toList());

        Object[][] data = new Object[customers.size()][columnNames.length];
        for (int i = 0; i < customers.size(); i++) {
            User customer = customers.get(i);
            data[i][0] = customer.getFirstName();
            data[i][1] = customer.getLastName();
            data[i][2] = customer.getUserName(); // Add Username
        }

        return new JTable(data, columnNames);
    }


    private void handleUserActivation(JTable inactiveTable, JTable activeTable) {
        int selectedRow = inactiveTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "No customer selected.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String username = (String) inactiveTable.getValueAt(selectedRow, 2); // Correct column index
        User user = cafe.DB.getUsers().get(username);
        if (user != null) {
            user.setActive(true);
            updateTextFileStatus(user); // Update the text file
            JOptionPane.showMessageDialog(this, "Customer activated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            refreshTables(admin, activeTable, inactiveTable);
        } else {
            JOptionPane.showMessageDialog(this, "User not found.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void handleUserDeactivation(JTable activeTable, JTable inactiveTable) {
        int selectedRow = activeTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "No customer selected.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String username = (String) activeTable.getValueAt(selectedRow, 2); // Correct column index
        User user = cafe.DB.getUsers().get(username);
        if (user != null) {
            user.setActive(false);
            updateTextFileStatus(user); // Update the text file
            JOptionPane.showMessageDialog(this, "Customer deactivated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            refreshTables(admin, activeTable, inactiveTable);
        } else {
            JOptionPane.showMessageDialog(this, "User not found.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }


    private void handleUserDeactivation(Admin admin, JTable activeTable, JTable inactiveTable) {
        int selectedRow = activeTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "No customer selected.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String username = (String) activeTable.getValueAt(selectedRow, 3); // Get username from the table
        User user = cafe.DB.getUsers().get(username); // Fetch the user from the database
        if (user != null) {
            user.setActive(false); // Update the user's active status
            admin.deactivateUser(username); // Deactivate the user in the system
            updateTextFileStatus(user); // Save the updated status to the text file
            JOptionPane.showMessageDialog(this, "Customer deactivated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);

            // Refresh both tables
            refreshTables(admin, activeTable, inactiveTable);
        } else {
            JOptionPane.showMessageDialog(this, "User not found.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void refreshTables(Admin admin, JTable activeTable, JTable inactiveTable) {
        // Update Active Users Table
        updateTable(activeTable, admin, true);

        // Update Inactive Users Table
        updateTable(inactiveTable, admin, false);
    }
    private void updateTextFileStatus(User user) {
        String filePath = "src/gui/finalproject/src/resources/cafeData.txt"; // Path to the text file

        try {
            // Read all lines from the file
            List<String> lines = java.nio.file.Files.readAllLines(java.nio.file.Paths.get(filePath));

            // Update the line corresponding to the user
            List<String> updatedLines = lines.stream()
                    .map(line -> {
                        if (line.contains(";" + user.getUserName() + ";")) {
                            String[] parts = line.split(";");
                            parts[6] = Boolean.toString(user.isActive()); // Update the active status
                            return String.join(";", parts);
                        }
                        return line;
                    })
                    .collect(Collectors.toList());

            // Write the updated lines back to the file
            java.nio.file.Files.write(java.nio.file.Paths.get(filePath), updatedLines);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error updating the text file: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }


    private void handleAddCustomer(Admin admin, JTable activeTable, JTable inactiveTable) {
        JTextField firstNameField = new JTextField(15);
        JTextField lastNameField = new JTextField(15);
        JTextField emailField = new JTextField(15);
        JTextField usernameField = new JTextField(15);
        JPasswordField passwordField = new JPasswordField(15);
        JCheckBox activeCheckbox = new JCheckBox("Active");
        JComboBox<String> roleComboBox = new JComboBox<>(new String[]{"Customer", "Admin"});

        JPanel panel = new JPanel(new GridLayout(7, 2, 5, 5));
        panel.add(new JLabel("First Name:"));
        panel.add(firstNameField);
        panel.add(new JLabel("Last Name:"));
        panel.add(lastNameField);
        panel.add(new JLabel("Email:"));
        panel.add(emailField);
        panel.add(new JLabel("Username:"));
        panel.add(usernameField);
        panel.add(new JLabel("Password:"));
        panel.add(passwordField);
        panel.add(new JLabel("Role:"));
        panel.add(roleComboBox);
        panel.add(new JLabel("Status:"));
        panel.add(activeCheckbox);

        int result = JOptionPane.showConfirmDialog(this, panel, "Add New User", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (result == JOptionPane.OK_OPTION) {
            try {
                String firstName = firstNameField.getText().trim();
                String lastName = lastNameField.getText().trim();
                String email = emailField.getText().trim();
                String username = usernameField.getText().trim();
                String password = new String(passwordField.getPassword());
                boolean isActive = activeCheckbox.isSelected();
                String role = (String) roleComboBox.getSelectedItem();

                User newUser;
                if ("Admin".equalsIgnoreCase(role)) {
                    newUser = new Admin(firstName, lastName, email, username, password, isActive);
                } else {
                    newUser = new Customer(firstName, lastName, email, username, password, isActive);
                }

                cafe.DB.addUser(newUser);
                JOptionPane.showMessageDialog(this, "User added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);

                refreshTablesWithSorting(admin, activeTable, inactiveTable, "First Name", "Ascending");
            } catch (CustomExceptions.UserAlreadyExistsException ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void handleEditCustomer(Admin admin, JTable activeTable, JTable inactiveTable) {
        JTable selectedTable = activeTable.getSelectedRow() != -1 ? activeTable : inactiveTable;
        int selectedRow = selectedTable.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "No customer selected.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String username = (String) selectedTable.getValueAt(selectedRow, 3);
        User customer = cafe.DB.getUsers().get(username);
        if (customer == null) {
            JOptionPane.showMessageDialog(this, "Error: User not found.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        JTextField firstNameField = new JTextField(customer.getFirstName(), 15);
        JTextField lastNameField = new JTextField(customer.getLastName(), 15);
        JTextField emailField = new JTextField(customer.getEmail(), 15);
        JTextField usernameField = new JTextField(customer.getUserName(), 15);
        JPasswordField passwordField = new JPasswordField(customer.getPassword(), 15);
        JCheckBox activeCheckbox = new JCheckBox("Active", customer.isActive());

        JPanel panel = new JPanel(new GridLayout(6, 2, 5, 5));
        panel.add(new JLabel("First Name:"));
        panel.add(firstNameField);
        panel.add(new JLabel("Last Name:"));
        panel.add(lastNameField);
        panel.add(new JLabel("Email:"));
        panel.add(emailField);
        panel.add(new JLabel("Username:"));
        panel.add(usernameField);
        panel.add(new JLabel("Password:"));
        panel.add(passwordField);
        panel.add(new JLabel("Status:"));
        panel.add(activeCheckbox);

        int result = JOptionPane.showConfirmDialog(this, panel, "Edit Customer", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (result == JOptionPane.OK_OPTION) {
            // Update customer object
            String newFirstName = firstNameField.getText().trim();
            String newLastName = lastNameField.getText().trim();
            String newEmail = emailField.getText().trim();
            String newUsername = usernameField.getText().trim();
            String newPassword = new String(passwordField.getPassword());
            boolean isActive = activeCheckbox.isSelected();

            customer.setFirstName(newFirstName);
            customer.setLastName(newLastName);
            customer.setEmail(newEmail);
            customer.setUserName(newUsername);
            customer.setPassword(newPassword);
            customer.setActive(isActive);

            // Update the text file with the edited customer data
            updateTextFileAfterEdit(username, customer);

            JOptionPane.showMessageDialog(this, "Customer updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);

            // Update the tables directly
            updateTable(activeTable, true); // Refresh active customers table
            updateTable(inactiveTable, false); // Refresh inactive customers table
        }
    }

    private void updateTable(JTable table, boolean isActive) {
        String[] columnNames = {"First Name", "Last Name", "Email", "Username"};
        List<User> customers = cafe.DB.getUsers().values().stream()
                .filter(user -> user.getRole().equalsIgnoreCase("Customer") && user.isActive() == isActive)
                .collect(Collectors.toList());

        Object[][] data = new Object[customers.size()][columnNames.length];
        for (int i = 0; i < customers.size(); i++) {
            User customer = customers.get(i);
            data[i][0] = customer.getFirstName();
            data[i][1] = customer.getLastName();
            data[i][2] = customer.getEmail();
            data[i][3] = customer.getUserName();
        }

        table.setModel(new javax.swing.table.DefaultTableModel(data, columnNames));
    }
private void updateTable(JTable table, Admin admin, boolean isActive) {
        String[] columnNames = {"First Name", "Last Name", "Email", "Username"};
        List<User> customers = cafe.DB.getUsers().values().stream()
                .filter(user -> user.getRole().equalsIgnoreCase("Customer") && user.isActive() == isActive)
                .collect(Collectors.toList());

        Object[][] data = new Object[customers.size()][columnNames.length];
        for (int i = 0; i < customers.size(); i++) {
            User customer = customers.get(i);
            data[i][0] = customer.getFirstName();
            data[i][1] = customer.getLastName();
            data[i][2] = customer.getEmail();
            data[i][3] = customer.getUserName();
        }

        table.setModel(new javax.swing.table.DefaultTableModel(data, columnNames));
    }

    private void updateTextFileAfterEdit(String oldUsername, User updatedCustomer) {
        String filePath = "src/gui/finalproject/src/resources/cafeData.txt";

        try {
            List<String> lines = java.nio.file.Files.readAllLines(java.nio.file.Paths.get(filePath));

            List<String> updatedLines = lines.stream()
                    .map(line -> {
                        if (line.contains(";" + oldUsername + ";")) {
                            return updatedCustomer.toDataString(); // Replace line with updated data
                        }
                        return line;
                    })
                    .collect(Collectors.toList());

            java.nio.file.Files.write(java.nio.file.Paths.get(filePath), updatedLines);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error updating the text file: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }


    private void handleDeleteCustomer(Admin admin, JTable activeTable, JTable inactiveTable) {
        JTable selectedTable = activeTable.getSelectedRow() != -1 ? activeTable : inactiveTable;
        int selectedRow = selectedTable.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "No customer selected.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String username = (String) selectedTable.getValueAt(selectedRow, 3);
        int confirmation = JOptionPane.showConfirmDialog(this, 
                "Are you sure you want to delete this customer?", 
                "Confirm Deletion", JOptionPane.YES_NO_OPTION);

        if (confirmation == JOptionPane.YES_OPTION) {
            // Remove user from the database
            cafe.DB.getUsers().remove(username);

            // Update the text file to remove the customer
            updateTextFileAfterDeletion(username);

            JOptionPane.showMessageDialog(this, 
                    "Customer removed successfully!", 
                    "Success", JOptionPane.INFORMATION_MESSAGE);

            // Refresh the tables
            refreshTablesWithSorting(admin, activeTable, inactiveTable, "First Name", "Ascending");
        }
    }

    private void updateTextFileAfterDeletion(String username) {
        // File path to the text file
        String filePath = "src/gui/finalproject/src/resources/cafeData.txt";

        try {
            // Read all lines from the file
            List<String> lines = java.nio.file.Files.readAllLines(java.nio.file.Paths.get(filePath));

            // Filter out the line containing the deleted username
            List<String> updatedLines = lines.stream()
                    .filter(line -> !line.contains(";" + username + ";"))
                    .collect(Collectors.toList());

            // Write the updated lines back to the file
            java.nio.file.Files.write(java.nio.file.Paths.get(filePath), updatedLines);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, 
                    "Error updating the text file: " + e.getMessage(), 
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }



    private void refreshTablesWithSorting(Admin admin, JTable activeTable, JTable inactiveTable, String sortBy, String sortOrder) {
        Comparator<User> comparator;
        if ("First Name".equals(sortBy)) {
            comparator = Comparator.comparing(User::getFirstName);
        } else {
            comparator = Comparator.comparing(User::getLastName);
        }

        if ("Descending".equals(sortOrder)) {
            comparator = comparator.reversed();
        }

        // Update Active Users Table
        List<User> activeCustomers = cafe.DB.getUsers().values().stream()
                .filter(user -> user.getRole().equalsIgnoreCase("Customer") && user.isActive())
                .sorted(comparator)
                .collect(Collectors.toList());
        updateTableData(activeTable, activeCustomers);

        // Update Inactive Users Table
        List<User> inactiveCustomers = cafe.DB.getUsers().values().stream()
                .filter(user -> user.getRole().equalsIgnoreCase("Customer") && !user.isActive())
                .sorted(comparator)
                .collect(Collectors.toList());
        updateTableData(inactiveTable, inactiveCustomers);
    }



    private void updateTableData(JTable table, List<User> users) {
        // Create new data array from the provided list of users
        Object[][] data = new Object[users.size()][4];
        for (int i = 0; i < users.size(); i++) {
            User user = users.get(i);
            data[i][0] = user.getFirstName();
            data[i][1] = user.getLastName();
            data[i][2] = user.getEmail();
            data[i][3] = user.getUserName();
        }

        // Update the table model with the new data
        String[] columnNames = {"First Name", "Last Name", "Email", "Username"};
        table.setModel(new javax.swing.table.DefaultTableModel(data, columnNames));
    }
}
