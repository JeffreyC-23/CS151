package guiFinals;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.util.List;
import java.util.stream.Collectors;

public class CafeMenuGUI {

    private JFrame f;
    private JTextArea menuDisplay;
    private JCheckBox lunchCheckBox;
    private JCheckBox dinnerCheckBox;
    private JRadioButton originalRadio;
    private JRadioButton sortedRadio;
    private JComboBox<String> sortOrderComboBox;
    private JButton sortButton;
    private JButton exitButton;

    private PancakeHouseMenu pancakeHouseMenu;
    private DinerMenu dinerMenu;

    public CafeMenuGUI() {
        pancakeHouseMenu = new PancakeHouseMenu();
        dinerMenu = new DinerMenu();

        // Initialize f
        f = new JFrame("Cafe Menu");
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setSize(600, 400);
        f.setLayout(new BorderLayout());

        // Top Panel
     // Top Panel
        JPanel topPanel = new JPanel(new GridLayout(1, 2));

        // Title Label
        JPanel titleP = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JLabel titleL = new JLabel("Cafe Menu", JLabel.LEFT);
        titleL.setFont(new Font("Arial", Font.BOLD, 16));
        titleP.add(titleL);
        
        // Exit Button
        JPanel buttonP = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        exitButton = new JButton("Exit");
        exitButton.addActionListener(e -> System.exit(0));
        buttonP.add(exitButton);

        // Add title and button panels to topPanel
        topPanel.add(titleP);
        topPanel.add(buttonP);

        f.add(topPanel, BorderLayout.NORTH);

        
        JPanel bottomPanel = new JPanel();
        bottomPanel.setLayout(new BoxLayout(bottomPanel, BoxLayout.Y_AXIS));
        
        JPanel leftP = new JPanel();
        leftP.setLayout(new BoxLayout(leftP, BoxLayout.X_AXIS));

        // Checkboxes
        lunchCheckBox = new JCheckBox("Breakfast/Lunch");
        dinnerCheckBox = new JCheckBox("Dinner");
        leftP.add(lunchCheckBox);
        leftP.add(dinnerCheckBox);
        
        JPanel x = new JPanel();
        x.setLayout(new BoxLayout(x, BoxLayout.X_AXIS));
        bottomPanel.add(leftP, BorderLayout.NORTH);
        
        // RadioButtons
        ButtonGroup orderGroup = new ButtonGroup();
        originalRadio = new JRadioButton("Original", true);
        sortedRadio = new JRadioButton("Sorted");
        orderGroup.add(originalRadio);
        orderGroup.add(sortedRadio);
        x.add(originalRadio);
        x.add(sortedRadio);

        // ComboBox for sorting order
        sortOrderComboBox = new JComboBox<>(new String[]{"Ascending", "Descending"});
        x.add(sortOrderComboBox);

        // Sort Button
        sortButton = new JButton("Sort");
        sortButton.addActionListener(this::handleSortAction);
        x.add(sortButton);

        bottomPanel.add(x, BorderLayout.SOUTH);
        f.add(bottomPanel, BorderLayout.SOUTH);
        
        
        // Center Panel (JScrollPane with JTextArea)
        menuDisplay = new JTextArea();
        menuDisplay.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(menuDisplay);
        f.add(scrollPane, BorderLayout.CENTER);

        f.setVisible(true);
    }

    private void handleSortAction(ActionEvent e) {
        boolean showLunch = lunchCheckBox.isSelected();
        boolean showDinner = dinnerCheckBox.isSelected();

        if (!showLunch && !showDinner) {
            menuDisplay.setText("Please select at least one menu to display.");
            return;
        }

        boolean sort = sortedRadio.isSelected();
        boolean ascending = sortOrderComboBox.getSelectedItem().equals("Ascending");

        StringBuilder displayText = new StringBuilder();

        if (showLunch) {
            displayText.append("LUNCH MENU:\n");
            displayText.append(getMenuText(pancakeHouseMenu, sort, ascending)).append("\n\n");
        }

        if (showDinner) {
            displayText.append("DINNER MENU:\n");
            displayText.append(getMenuText(dinerMenu, sort, ascending)).append("\n");
        }

        menuDisplay.setText(displayText.toString());
    }

    private String getMenuText(Menu menu, boolean sort, boolean ascending) {
        List<String> items = new ArrayList<>();
        for (String item : menu) {
            items.add(item);
        }

        if (sort) {
            items = items.stream()
                    .sorted(ascending ? Comparator.naturalOrder() : Comparator.reverseOrder())
                    .collect(Collectors.toList());
        }

        return String.join("\n", items);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(CafeMenuGUI::new);
    }
}
