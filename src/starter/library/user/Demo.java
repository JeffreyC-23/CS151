package starter.library.user;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.*;
import java.util.regex.Pattern;

public class Demo extends JFrame implements ActionListener {
    JButton btnExit = new JButton("Exit");
    JButton btnSort = new JButton("Sort");
    JButton btnSearch = new JButton("Search");
    LibraryUsers m_libraryUsers = new LibraryUsers("src/starter/library/user/Users.txt");
    JPanel jUsers = new JPanel();
    JComboBox<String> cbxSortCriteria;
    JComboBox<String> cbxSearchCriteria;
    JComboBox<String> sortOrder; // ComboBox for sorting order

    JTextField txtSearch = new JTextField("a regular expression ...");
    static boolean txtSearchFirstTimeClick = true;

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnExit) {
            System.exit(0);
        } else if (e.getSource() == btnSort) {
            String sortField = (String) cbxSortCriteria.getSelectedItem();
            boolean descending = "Descending".equals(sortOrder.getSelectedItem());
            m_libraryUsers.sort(sortField, descending);

            jUsers.removeAll();
            for (User u : m_libraryUsers) {
                JLabel label = new JLabel(u.toString());
                jUsers.add(label);
            }
            jUsers.updateUI();

        } else if (e.getSource() == btnSearch) {
            String regex = txtSearch.getText();
            if (regex.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter a search pattern.");
                return;
            }
            String cri = (String) cbxSearchCriteria.getSelectedItem();
            Pattern pattern = null;

            try {
                pattern = Pattern.compile(regex);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid regular expression.");
                return;
            }

            jUsers.removeAll();
            ArrayList<User> filteredUsers = m_libraryUsers.extract(pattern, cri);

            for (User u : filteredUsers) {
                JLabel label = new JLabel(u.toString());
                jUsers.add(label);
            }
            jUsers.updateUI();
        }
    }

    public JScrollPane buildUsersScrollPane() {
        jUsers.setLayout(new BoxLayout(jUsers, BoxLayout.Y_AXIS));

        for (User u : m_libraryUsers) {
            JLabel label = new JLabel(u.toString());
            jUsers.add(label);
        }

        return new JScrollPane(jUsers);
    }

    public JPanel buildPnlTop() {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.CENTER)); 
        JLabel lblTitle = new JLabel("Library Users");
        p.add(lblTitle);
        p.add(btnExit);
        p.setBackground(Color.lightGray);

        return p;
    }

    public JPanel buildUserDisplayPanel() {
        JPanel p = new JPanel(new BorderLayout());
        JScrollPane scroll = buildUsersScrollPane();
        p.add(scroll, BorderLayout.CENTER); 
        p.setBackground(Color.lightGray);

        return p;
    }

    public JPanel buildPnlSort() {
        final JLabel lblSort = new JLabel("Sort By");
        String[] criteria = {"ID", "Last Name", "First Name", "Email"};
        cbxSortCriteria = new JComboBox<>(criteria);

        String[] orderOptions = {"Ascending", "Descending"};
        sortOrder = new JComboBox<>(orderOptions); 

        JPanel p = new JPanel();
        p.setLayout(new BoxLayout(p, BoxLayout.X_AXIS));
        p.add(lblSort);
        p.add(cbxSortCriteria);
        p.add(sortOrder);
        p.add(btnSort);
        p.setBackground(Color.lightGray);

        return p;
    }

    class txtSearchEvent extends MouseAdapter {
        @Override
        public void mousePressed(MouseEvent ev) {
            if (txtSearchFirstTimeClick) {
                txtSearch.setText("");
                txtSearchFirstTimeClick = false;
            }
        }
    }

    public JPanel buildPnlSearch() {
        final JLabel lblSearch = new JLabel("Search By");
        String[] criteria = {"All Fields", "Last Name", "First Name", "ID", "Email"};
        cbxSearchCriteria = new JComboBox<>(criteria);

        JPanel p = new JPanel();
        p.setLayout(new BoxLayout(p, BoxLayout.X_AXIS));
        p.add(lblSearch);
        p.add(cbxSearchCriteria);
        p.add(txtSearch);
        p.add(btnSearch);

        p.setBackground(Color.lightGray);

        txtSearch.addMouseListener(new txtSearchEvent());

        return p;
    }

    public JPanel buildBigPanel(JPanel pnlTop, JPanel userDisplayPanel, JPanel pnlSort, JPanel pnlSearch) {
        JPanel p = new JPanel(new BorderLayout());
        p.add(pnlTop, BorderLayout.NORTH); 
        p.add(userDisplayPanel, BorderLayout.CENTER); 
        p.add(pnlSort, BorderLayout.SOUTH);

        return p;
    }

    public Demo() {
        btnExit.addActionListener(this);
        btnSort.addActionListener(this);
        btnSearch.addActionListener(this);

        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setBounds(100, 100, 600, 600);
        this.setLayout(new BorderLayout());
        this.setBackground(Color.lightGray);

        JPanel pnlTop = buildPnlTop();
        JPanel userDisplayPanel = buildUserDisplayPanel();
        JPanel pnlSort = buildPnlSort();
        JPanel pnlSearch = buildPnlSearch();

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.add(pnlTop, BorderLayout.NORTH);
        mainPanel.add(userDisplayPanel, BorderLayout.CENTER);
        mainPanel.add(pnlSort, BorderLayout.SOUTH);

        this.add(mainPanel, BorderLayout.CENTER);
        this.add(pnlSearch, BorderLayout.SOUTH); 
        
        this.setLocationRelativeTo(null); //CENTER THE FRAME TO SCREEN
        this.setVisible(true);
    }

    public static void main(String[] args) {
        new Demo();
    }
}
