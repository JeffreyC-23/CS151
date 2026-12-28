package gui.finalproject.src;

import javax.swing.*;
import javax.swing.text.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

public class CustomerDashboard extends JPanel {

    private User currentUser;
    private JPanel cardPanel;
    private CardLayout cardLayout;

    private JList<MenuItem> menuList;
    private DefaultListModel<MenuItem> menuListModel;

    private JList<MenuItem> cartList;
    private DefaultListModel<MenuItem> cartListModel;

    private JTextPane billPane;

    private JCheckBox breakfastCheckbox;
    private JCheckBox dinnerCheckbox;

    private JPanel tipPanel;
    private ButtonGroup tipGroup;
    private JRadioButton noTipButton;
    private JRadioButton tenPercentButton;
    private JRadioButton fifteenPercentButton;
    private JRadioButton twentyPercentButton;

    private JButton placeOrderButton;
    private JButton backButton;
    private JButton addToCartButton;
   
    private JComboBox<String> sortOrderDropdown;
    private JComboBox<String> sortFieldDropdown;
    private JButton sortButton;
   
    private JTextField searchField;
    private JButton searchButton;

    public CustomerDashboard(JPanel cardPanel, CardLayout cardLayout, User currentUser) {
        this.cardPanel = cardPanel;
        this.cardLayout = cardLayout;
        this.currentUser = currentUser;

        setLayout(new BorderLayout());
        initializeComponents();
        addComponents();
        addEventListeners();
    }

    private void initializeComponents() {
        // Menu list
        menuListModel = new DefaultListModel<>();
        menuList = new JList<>(menuListModel);
        menuList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        menuList.setCellRenderer((list, value, index, isSelected, cellHasFocus) -> {
            JLabel label = new JLabel(value.getTitle() + " - $" + value.getPrice());
            label.setOpaque(true);
            label.setBackground(isSelected ? Color.LIGHT_GRAY : Color.WHITE);
            return label;
        });
        loadMenu();

        // Cart list
        cartListModel = new DefaultListModel<>();
        cartList = new JList<>(cartListModel);
        cartList.setCellRenderer((list, value, index, isSelected, cellHasFocus) -> {
            JLabel label = new JLabel(value.getTitle() + " - $" + value.getPrice());
            label.setOpaque(true);
            label.setBackground(isSelected ? Color.LIGHT_GRAY : Color.WHITE);
            return label;
        });

        // Bill pane
        billPane = new JTextPane();
        billPane.setEditable(false);

        // Checkboxes for filtering menu
        breakfastCheckbox = new JCheckBox("Breakfast");
        dinnerCheckbox = new JCheckBox("Dinner");

        // Tip selection
        tipPanel = new JPanel();
        tipGroup = new ButtonGroup();
        noTipButton = new JRadioButton("No Tip", true);
        tenPercentButton = new JRadioButton("10%");
        fifteenPercentButton = new JRadioButton("15%");
        twentyPercentButton = new JRadioButton("20%");
        tipGroup.add(noTipButton);
        tipGroup.add(tenPercentButton);
        tipGroup.add(fifteenPercentButton);
        tipGroup.add(twentyPercentButton);

        tipPanel.setLayout(new GridLayout(1, 4));
        tipPanel.add(noTipButton);
        tipPanel.add(tenPercentButton);
        tipPanel.add(fifteenPercentButton);
        tipPanel.add(twentyPercentButton);

        // Buttons
        placeOrderButton = new JButton("Place Order");
        backButton = new JButton("Back to Welcome Screen");
        addToCartButton = new JButton("Add to Cart");
       
        // Sorting components
        sortOrderDropdown = new JComboBox<>(new String[]{"Ascending", "Descending"});
        sortFieldDropdown = new JComboBox<>(new String[]{"Title", "Price"});
        sortButton = new JButton("Sort");

        // Search components
        searchField = new JTextField(15);
        searchButton = new JButton("Search");
    }

    private void addComponents() {
        // Top panel for checkboxes
        JPanel topPanel = new JPanel(new FlowLayout());
        topPanel.add(breakfastCheckbox);//
        topPanel.add(dinnerCheckbox);//
       
        // Panel for sorting and searching
        JPanel sortSearchPanel = new JPanel(new FlowLayout());
        sortSearchPanel.add(new JLabel("Sort by:"));
        sortSearchPanel.add(sortFieldDropdown);
        sortSearchPanel.add(sortOrderDropdown);
        sortSearchPanel.add(sortButton);
        sortSearchPanel.add(new JLabel("Search:"));
        sortSearchPanel.add(searchField);
        sortSearchPanel.add(searchButton);

        // Add sort/search panel to the top panel
        topPanel.add(sortSearchPanel);

        // Left panel for menu
        JPanel menuPanel = new JPanel(new BorderLayout());
        menuPanel.add(new JLabel("Menu", SwingConstants.CENTER), BorderLayout.NORTH);
        menuPanel.add(new JScrollPane(menuList), BorderLayout.CENTER);

        // Right panel for cart and bill
        JPanel rightPanel = new JPanel(new BorderLayout());

        JPanel cartPanel = new JPanel(new BorderLayout());
        cartPanel.add(new JLabel("Cart", SwingConstants.CENTER), BorderLayout.NORTH);
        cartPanel.add(new JScrollPane(cartList), BorderLayout.CENTER);

        JPanel billPanel = new JPanel(new BorderLayout());
        billPanel.add(new JLabel("Bill", SwingConstants.CENTER), BorderLayout.NORTH);
        billPanel.add(new JScrollPane(billPane), BorderLayout.CENTER);

        JPanel rightSubPanel = new JPanel(new GridLayout(2, 1));
        rightSubPanel.add(cartPanel);
        rightSubPanel.add(billPanel);

        rightPanel.add(rightSubPanel, BorderLayout.CENTER);
        rightPanel.add(tipPanel, BorderLayout.SOUTH);

        // Bottom panel for buttons
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(addToCartButton);
        buttonPanel.add(placeOrderButton);
        buttonPanel.add(backButton);

        // Main layout
        add(topPanel, BorderLayout.NORTH); //
        add(menuPanel, BorderLayout.WEST);
        add(rightPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    private void addEventListeners() {
        breakfastCheckbox.addActionListener(e -> filterMenu());
        dinnerCheckbox.addActionListener(e -> filterMenu());
        addToCartButton.addActionListener(e -> addToCart());
        placeOrderButton.addActionListener(e -> placeOrder());
        backButton.addActionListener(e -> cardLayout.show(cardPanel, "Welcome"));
       
        sortButton.addActionListener(e -> {
            String field = sortFieldDropdown.getSelectedItem().toString().toLowerCase();
            boolean ascending = sortOrderDropdown.getSelectedItem().toString().equalsIgnoreCase("Ascending");
            MenuManager mangr = new MenuManager();
           
            List<MenuItem> sortedMenu = mangr.sortMenuItemsByField(field);

            if (!ascending) {
                Collections.reverse(sortedMenu);
            }

            menuListModel.clear();
            sortedMenu.forEach(menuListModel::addElement);
        });

        searchButton.addActionListener(e -> {
            String keyword = searchField.getText().trim();
            MenuManager mangr = new MenuManager();
            if (keyword.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter a search term.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            List<MenuItem> searchResults = mangr.searchMenuItems(keyword);

            menuListModel.clear();
            searchResults.forEach(menuListModel::addElement);
        });
       
        menuList.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) { // Detect double-click
                    MenuItem selectedItem = menuList.getSelectedValue();
                    if (selectedItem != null) {
                        // Open an information window
                        showItemInfoWindow(selectedItem);
                    }
                }
            }
        });
    }
   
    private void showItemInfoWindow(MenuItem menuItem) {
        // Create a dialog to show menu item details
        JDialog infoDialog = new JDialog((JFrame) SwingUtilities.getWindowAncestor(this), "Menu Item Information", true);
        infoDialog.setSize(700, 200);
        infoDialog.setLayout(new BorderLayout());

        // Content panel
        JPanel contentPanel = new JPanel(new GridLayout(5, 1, 10, 10));
        contentPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel titleLabel = new JLabel("Item: " + menuItem.getTitle());
        JLabel description = new JLabel("Description: " + menuItem.getDescription());
        JLabel id = new JLabel("Item ID: " + menuItem.getItemID());
        JLabel priceLabel = new JLabel("Price: $" + menuItem.getPrice());
        JLabel count = new JLabel("Count: " + menuItem.getCount());

        contentPanel.add(titleLabel);
        contentPanel.add(description);
        contentPanel.add(id);
        contentPanel.add(priceLabel);
        contentPanel.add(count);

        // Close button
        JButton closeButton = new JButton("Close");
        closeButton.addActionListener(e -> infoDialog.dispose());

        // Add components to the dialog
        infoDialog.add(contentPanel, BorderLayout.CENTER);
        infoDialog.add(closeButton, BorderLayout.SOUTH);

        // Show dialog
        infoDialog.setLocationRelativeTo(this);
        infoDialog.setVisible(true);
    }
   
    private void loadMenu() {
        menuListModel.clear();
        for (MenuItem item : cafe.DB.getMenu()) {
            menuListModel.addElement(item);
        }
    }

    private void filterMenu() {
        menuListModel.clear();
        for (MenuItem item : cafe.DB.getMenu()) {
            boolean isBreakfast = item.getMenuType().equalsIgnoreCase("Breakfast");
            boolean isDinner = item.getMenuType().equalsIgnoreCase("Dinner");
            if ((breakfastCheckbox.isSelected() && isBreakfast) ||
                (dinnerCheckbox.isSelected() && isDinner) ||
                (!breakfastCheckbox.isSelected() && !dinnerCheckbox.isSelected())) {
                menuListModel.addElement(item);
            }
        }
    }

    private void addToCart() {
        MenuItem selectedItem = menuList.getSelectedValue();
        if (selectedItem != null) {
            cartListModel.addElement(selectedItem);
           
            double subtotal = 0;
            ArrayList<String> names = new ArrayList();
            for (int i = 0; i < cartListModel.size(); i++) {
                subtotal += cartListModel.get(i).getPrice();
                names.add(cartListModel.get(i).getTitle() + " - "
                + cartListModel.get(i).getPrice());
            }

            double tax = subtotal * 0.1;
            double tip = 0;

            if (tenPercentButton.isSelected()) tip = subtotal * 0.1;
            if (fifteenPercentButton.isSelected()) tip = subtotal * 0.15;
            if (twentyPercentButton.isSelected()) tip = subtotal * 0.2;

            double total = subtotal + tax + tip;
           
            String formattedCart = String.join("\n", names);
            billPane.setText(String.format(
                "%s\n\nSubtotal: $%.2f\nTax: $%.2f\nTip: $%.2f\nTotal: $%.2f",
                formattedCart, subtotal, tax, tip, total
            ));
        } else {
            JOptionPane.showMessageDialog(this, "Please select an item to add to the cart.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void placeOrder() {
        if (cartListModel.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Your cart is empty!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        JOptionPane.showMessageDialog(this, "Order placed successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
    }
}