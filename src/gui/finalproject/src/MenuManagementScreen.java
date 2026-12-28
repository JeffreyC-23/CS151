package gui.finalproject.src;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.stream.Collectors;

public class MenuManagementScreen extends JPanel {

    private JTable currentSeasonTable;
    private JTable offSeasonTable;
    private Admin admin;
    private CardLayout cardLayout;
    private JPanel cardPanel;
    private JCheckBox breakfastCheckbox;
    private JCheckBox dinnerCheckbox;

    public MenuManagementScreen(Admin admin, CardLayout cardLayout, JPanel cardPanel) {
        this.cardLayout = cardLayout;
        this.cardPanel = cardPanel;

        setLayout(new BorderLayout());

        // Panels for tables and buttons
        JPanel tablePanel = createItemPanels();
        JPanel buttonPanel = createActionButtons();
        JPanel sortSearchPanel = createSortSearchPanel();

        // User Info Panel (Top-right corner)
        JPanel userInfoPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JLabel adminInfoLabel = new JLabel(admin.getFirstName() + " " + admin.getLastName() + ": " + admin.getUserName());
        JButton logoutButton = new JButton("Log Out");
        breakfastCheckbox = new JCheckBox("Breakfast");
        dinnerCheckbox = new JCheckBox("Dinner");
        breakfastCheckbox.addActionListener(e -> filterMenu());
        dinnerCheckbox.addActionListener(e -> filterMenu());
        logoutButton.addActionListener(e -> System.exit(0)); // Exit the application
        userInfoPanel.add(breakfastCheckbox);
        userInfoPanel.add(dinnerCheckbox);
        userInfoPanel.add(logoutButton);
        userInfoPanel.add(adminInfoLabel);
        userInfoPanel.add(logoutButton);

        // Combined Button Panel
        JPanel combinedButtonPanel = new JPanel(new BorderLayout());
        combinedButtonPanel.add(buttonPanel, BorderLayout.NORTH); // Add/Edit/Delete Buttons at the top
        combinedButtonPanel.add(sortSearchPanel, BorderLayout.SOUTH); // Sort Options at the bottom

        // Layout Configuration
        add(tablePanel, BorderLayout.CENTER);
        add(combinedButtonPanel, BorderLayout.SOUTH);
        add(userInfoPanel, BorderLayout.NORTH);

        refreshTables();
    }

    private JPanel createItemPanels() {
        currentSeasonTable = createTable(true);
        offSeasonTable = createTable(false);

        JPanel currentPanel = new JPanel(new BorderLayout());
        currentPanel.setBorder(BorderFactory.createTitledBorder("Current Season Items"));
        currentPanel.add(new JScrollPane(currentSeasonTable), BorderLayout.CENTER);

        JPanel offSeasonPanel = new JPanel(new BorderLayout());
        offSeasonPanel.setBorder(BorderFactory.createTitledBorder("Off-Season Items"));
        offSeasonPanel.add(new JScrollPane(offSeasonTable), BorderLayout.CENTER);

        JPanel panel = new JPanel(new GridLayout(1, 2, 10, 10));
        panel.add(currentPanel);
        panel.add(offSeasonPanel);
        return panel;
    }

    private JTable createTable(boolean isCurrentSeason) {
        String[] columnNames = {"Title", "Price"};
        DefaultTableModel model = new DefaultTableModel(columnNames, 0);
        JTable table = new JTable(model);
        refreshTableData(table, isCurrentSeason);
        return table;
    }

    private JPanel createActionButtons() {
        JButton backButton = new JButton("Back");
        backButton.addActionListener(e -> switchToDashboard());

        JButton addButton = new JButton("Add");
        JButton editButton = new JButton("Edit");
        JButton removeButton = new JButton("Delete");
        JButton activateButton = new JButton("Re-activate");
        JButton deactivateButton = new JButton("Deactivate");

        addButton.addActionListener(e -> handleAdd());
        editButton.addActionListener(e -> handleEdit());
        removeButton.addActionListener(e -> handleRemove());
        activateButton.addActionListener(e -> handleActivate());
        deactivateButton.addActionListener(e -> handleDeactivate());

        JPanel panel = new JPanel(new GridLayout(1, 6, 10, 10));
        panel.add(backButton);
        panel.add(addButton);
        panel.add(editButton);
        panel.add(removeButton);
        panel.add(activateButton);
        panel.add(deactivateButton);
        return panel;
    }

    private JPanel createSortSearchPanel() {
        JComboBox<String> sortByComboBox = new JComboBox<>(new String[]{"Title", "Price"});
        JComboBox<String> sortOrderComboBox = new JComboBox<>(new String[]{"Ascending", "Descending"});
        JButton sortButton = new JButton("Sort");
        JTextField searchField = new JTextField(15);
        JButton searchButton = new JButton("Search");

        sortButton.addActionListener(e -> handleSort((String) sortByComboBox.getSelectedItem(), (String) sortOrderComboBox.getSelectedItem()));
        searchButton.addActionListener(e -> handleSearch(searchField.getText()));

        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        panel.add(new JLabel("Sort By:"));
        panel.add(sortByComboBox);
        panel.add(new JLabel("Order:"));
        panel.add(sortOrderComboBox);
        panel.add(sortButton);
        panel.add(new JLabel("Search:"));
        panel.add(searchField);
        panel.add(searchButton);
        return panel;
    }

    private void switchToDashboard() {
        cardLayout.show(cardPanel, "AdminDashboard");
    }

    private void handleSort(String sortBy, String sortOrder) {
        Comparator<MenuItem> comparator;

        // Determine the comparator based on the selected sort field
        switch (sortBy) {
            case "Title":
                comparator = Comparator.comparing(MenuItem::getTitle);
                break;
            case "Price":
                comparator = Comparator.comparing(MenuItem::getPrice);
                break;
            default:
                JOptionPane.showMessageDialog(this, "Invalid sort field selected.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
        }

        // Reverse the comparator if the sort order is descending
        if ("Descending".equals(sortOrder)) {
            comparator = comparator.reversed();
        }

        // Sort the current and off-season items
        ArrayList<MenuItem> sortedItems = (ArrayList<MenuItem>) cafe.DB.getMenu().stream()
                .sorted(comparator)
                .collect(Collectors.toCollection(ArrayList::new));

        // Update the tables with the sorted data
        updateTableData(currentSeasonTable, sortedItems, true);
        updateTableData(offSeasonTable, sortedItems, false);

        JOptionPane.showMessageDialog(this, "Items sorted successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
    }

    private void handleSearch(String query) {
        if (query == null || query.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a search query.", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Filter items by checking if the query matches the title or description
        ArrayList<MenuItem> filteredItems = (ArrayList<MenuItem>) cafe.DB.getMenu().stream()
                .filter(item -> item.getTitle().toLowerCase().contains(query.toLowerCase())
                        || item.getDescription().toLowerCase().contains(query.toLowerCase()))
                .collect(Collectors.toCollection(ArrayList::new));

        // Update the tables with the filtered data
        updateTableData(currentSeasonTable, filteredItems, true);
        updateTableData(offSeasonTable, filteredItems, false);

        JOptionPane.showMessageDialog(this, "Search completed!", "Success", JOptionPane.INFORMATION_MESSAGE);
    }

    private void updateTableData(JTable table, ArrayList<MenuItem> items, boolean isCurrentSeason) {
        DefaultTableModel model = (DefaultTableModel) table.getModel();
        model.setRowCount(0); // Clear existing rows

        // Filter items based on the season and populate the table
        items.stream()
                .filter(item -> item.isCurrent() == isCurrentSeason)
                .forEach(item -> model.addRow(new Object[]{
                        item.getTitle(),
                        item.getPrice(),
                     
                }));
    }

    private void refreshTables() {
        refreshTableData(currentSeasonTable, true);
        refreshTableData(offSeasonTable, false);
    }

    private void refreshTableData(JTable table, boolean isCurrentSeason) {
        DefaultTableModel model = (DefaultTableModel) table.getModel();
        model.setRowCount(0);
        ArrayList<MenuItem> items = (ArrayList<MenuItem>) cafe.DB.getMenu().stream()
                .filter(item -> item.isCurrent() == isCurrentSeason)
                .collect(Collectors.toCollection(ArrayList::new));
        for (MenuItem item : items) {
            model.addRow(new Object[]{item.getTitle(),  item.getPrice(), });
        }
    }

    private void handleAdd() {
        JTextField titleField = new JTextField(15);
        JTextField descriptionField = new JTextField(15);
        JTextField itemIDField = new JTextField(15);
        JTextField priceField = new JTextField(15);
        JTextField countField = new JTextField(15);
        JCheckBox currentCheckbox = new JCheckBox("Current Season");
        JComboBox<String> typeComboBox = new JComboBox<>(new String[]{"Diner", "Pancake"}); // ComboBox for menu type

        JPanel panel = new JPanel(new GridLayout(7, 2, 5, 5)); // Adjusted grid layout for extra row
        panel.add(new JLabel("Title:"));
        panel.add(titleField);
        panel.add(new JLabel("Description:"));
        panel.add(descriptionField);
        panel.add(new JLabel("Item ID:"));
        panel.add(itemIDField);
        panel.add(new JLabel("Price:"));
        panel.add(priceField);
        panel.add(new JLabel("Count:"));
        panel.add(countField);
        panel.add(new JLabel("In Season:"));
        panel.add(currentCheckbox);
        panel.add(new JLabel("Type:")); // Label for ComboBox
        panel.add(typeComboBox);       // ComboBox added to panel

        int result = JOptionPane.showConfirmDialog(this, panel, "Add New Item", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (result == JOptionPane.OK_OPTION) {
            try {
                String title = titleField.getText().trim();
                String description = descriptionField.getText().trim();
                String itemID = itemIDField.getText().trim();
                float price = Float.parseFloat(priceField.getText().trim());
                int count = Integer.parseInt(countField.getText().trim());
                boolean isCurrent = currentCheckbox.isSelected();
                String type = (String) typeComboBox.getSelectedItem(); // Get selected type

                MenuItem newItem;
                if ("Diner".equals(type)) {
                    newItem = new DinerMenuItem(title, itemID, description, price, count, isCurrent); // Assuming DinerMenuItem class
                } else {
                    newItem = new PancakeMenuItem(title, itemID, description, price, count, isCurrent); // Assuming PancakeMenuItem class
                }

                cafe.DB.addMenuItem(newItem);
                cafe.DB.saveData(); // Save to text file
                refreshTables();
                JOptionPane.showMessageDialog(this, "Item added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error adding item: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }


    private void handleEdit() {
        JTable selectedTable = currentSeasonTable.getSelectedRow() != -1 ? currentSeasonTable : offSeasonTable;
        int selectedRow = selectedTable.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "No item selected.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String itemID = (String) selectedTable.getValueAt(selectedRow, 2);
        MenuItem item = cafe.DB.getMenuItem(itemID);

        if (item == null) {
            JOptionPane.showMessageDialog(this, "Error: Item not found.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        JTextField titleField = new JTextField(item.getTitle(), 15);
        JTextField descriptionField = new JTextField(item.getDescription(), 15);
        JTextField priceField = new JTextField(String.valueOf(item.getPrice()), 15);
        JTextField countField = new JTextField(String.valueOf(item.getCount()), 15);
        JCheckBox currentCheckbox = new JCheckBox("Current Season", item.isCurrent());
        JComboBox<String> typeComboBox = new JComboBox<>(new String[]{"Diner", "Pancake"}); // ComboBox for menu type

        // Pre-select the type based on the item's class
        if (item instanceof DinerMenuItem) {
            typeComboBox.setSelectedItem("Diner");
        } else if (item instanceof PancakeMenuItem) {
            typeComboBox.setSelectedItem("Pancake");
        }

        JPanel panel = new JPanel(new GridLayout(6, 2, 5, 5));
        panel.add(new JLabel("Title:"));
        panel.add(titleField);
        panel.add(new JLabel("Description:"));
        panel.add(descriptionField);
        panel.add(new JLabel("Price:"));
        panel.add(priceField);
        panel.add(new JLabel("Count:"));
        panel.add(countField);
        panel.add(new JLabel("In Season:"));
        panel.add(currentCheckbox);
        panel.add(new JLabel("Type:")); // Label for ComboBox
        panel.add(typeComboBox);       // ComboBox added to panel

        int result = JOptionPane.showConfirmDialog(this, panel, "Edit Item", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (result == JOptionPane.OK_OPTION) {
            try {
                String title = titleField.getText().trim();
                String description = descriptionField.getText().trim();
                float price = Float.parseFloat(priceField.getText().trim());
                int count = Integer.parseInt(countField.getText().trim());
                boolean isCurrent = currentCheckbox.isSelected();
                String selectedType = (String) typeComboBox.getSelectedItem();

                // Replace the item in the database with the updated version
                MenuItem updatedItem;
                if ("Diner".equals(selectedType)) {
                    updatedItem = new DinerMenuItem(title, itemID, description, price, count, isCurrent);
                } else {
                    updatedItem = new PancakeMenuItem(title, itemID, description, price, count, isCurrent);
                }

                // Update the database
                cafe.DB.removeMenuItem(itemID); // Remove the old item
                cafe.DB.addMenuItem(updatedItem); // Add the updated item
                cafe.DB.saveData(); // Save changes to text file

                refreshTables();
                JOptionPane.showMessageDialog(this, "Item updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error updating item: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }


    private void handleRemove() {
        JTable selectedTable = currentSeasonTable.getSelectedRow() != -1 ? currentSeasonTable : offSeasonTable;
        int selectedRow = selectedTable.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "No item selected.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String itemID = (String) selectedTable.getValueAt(selectedRow, 2);
        int confirmation = JOptionPane.showConfirmDialog(this, "Are you sure you want to remove this item?", "Confirm Removal", JOptionPane.YES_NO_OPTION);

        if (confirmation == JOptionPane.YES_OPTION) {
            cafe.DB.getMenu().removeIf(item -> item.getItemID().equals(itemID));
            cafe.DB.saveData(); // Save changes to text file
            refreshTables();
            JOptionPane.showMessageDialog(this, "Item removed successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void handleActivate() {
        int selectedRow = offSeasonTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "No item selected.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String itemID = (String) offSeasonTable.getValueAt(selectedRow, 2);
        MenuItem item = cafe.DB.getMenuItem(itemID);

        if (item != null) {
            item.setCurrent(true);
            cafe.DB.saveData(); // Save changes to text file
            refreshTables();
            JOptionPane.showMessageDialog(this, "Item activated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void handleDeactivate() {
        int selectedRow = currentSeasonTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "No item selected.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String itemID = (String) currentSeasonTable.getValueAt(selectedRow, 2);
        MenuItem item = cafe.DB.getMenuItem(itemID);

        if (item != null) {
            item.setCurrent(false);
            cafe.DB.saveData(); // Save changes to text file
            refreshTables();
            JOptionPane.showMessageDialog(this, "Item deactivated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
        }
    }
   
    private void filterMenu() {
        ArrayList<MenuItem> filteredItems = new ArrayList<>();
        for (MenuItem item : cafe.DB.getMenu()) {
            boolean isBreakfast = item.getMenuType().equalsIgnoreCase("Breakfast");
            boolean isDinner = item.getMenuType().equalsIgnoreCase("Dinner");

            if ((breakfastCheckbox.isSelected() && isBreakfast) ||
                (dinnerCheckbox.isSelected() && isDinner) ||
                (!breakfastCheckbox.isSelected() && !dinnerCheckbox.isSelected())) {
                filteredItems.add(item);
            }
        }

        // Update the tables with the filtered items
        updateTableData(currentSeasonTable, filteredItems, true);
        updateTableData(offSeasonTable, filteredItems, false);
    }
   
   
}