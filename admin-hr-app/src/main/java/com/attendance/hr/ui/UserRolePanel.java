package com.attendance.hr.ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;

public class UserRolePanel extends JPanel {

    private final Color BACKGROUND = new Color(241, 245, 249);
    private final Color WHITE = Color.WHITE;
    private final Color TEXT = new Color(30, 41, 59);
    private final Color PRIMARY = new Color(37, 99, 235);
    private final Color GREEN = new Color(22, 163, 74);
    private final Color RED = new Color(220, 38, 38);

    private DefaultTableModel model;
    private JTable table;
    private TableRowSorter<DefaultTableModel> sorter;

    private JTextField searchField;
    private JComboBox<String> roleFilter;

    public UserRolePanel() {

        setLayout(new BorderLayout(20, 20));
        setBackground(BACKGROUND);
        setBorder(new EmptyBorder(30, 35, 30, 35));

        add(buildHeader(), BorderLayout.NORTH);
        add(buildMainContent(), BorderLayout.CENTER);

        loadDemoUsers();
    }

    // HEADER
    private JPanel buildHeader() {

        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);

        JPanel titlePanel = new JPanel();
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
        titlePanel.setOpaque(false);

        JLabel title = new JLabel("User & Role Management");
        title.setFont(new Font("SansSerif", Font.BOLD, 27));
        title.setForeground(TEXT);

        JLabel subtitle = new JLabel(
                "Manage user accounts, roles and account status."
        );
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 13));
        subtitle.setForeground(new Color(100, 116, 139));

        titlePanel.add(title);
        titlePanel.add(Box.createVerticalStrut(7));
        titlePanel.add(subtitle);

        JLabel demoLabel = new JLabel("DEMO DATA");
        demoLabel.setOpaque(true);
        demoLabel.setBackground(new Color(254, 243, 199));
        demoLabel.setForeground(new Color(146, 64, 14));
        demoLabel.setFont(new Font("SansSerif", Font.BOLD, 11));
        demoLabel.setBorder(new EmptyBorder(9, 12, 9, 12));

        header.add(titlePanel, BorderLayout.WEST);
        header.add(demoLabel, BorderLayout.EAST);

        return header;
    }

    // MAIN CONTENT
    private JPanel buildMainContent() {

        JPanel main = new JPanel(new BorderLayout(15, 15));
        main.setOpaque(false);

        main.add(buildToolbar(), BorderLayout.NORTH);
        main.add(buildTable(), BorderLayout.CENTER);
        main.add(buildActions(), BorderLayout.SOUTH);

        return main;
    }

    // TOOLBAR
    private JPanel buildToolbar() {

        JPanel toolbar = new JPanel(new BorderLayout(10, 10));
        toolbar.setBackground(WHITE);
        toolbar.setBorder(new EmptyBorder(15, 15, 15, 15));

        JPanel filters = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        filters.setOpaque(false);

        searchField = new JTextField(20);
        searchField.setPreferredSize(new Dimension(220, 35));

        roleFilter = new JComboBox<>(new String[]{
                "All Roles",
                "Admin",
                "HR",
                "Manager",
                "Employee"
        });

        roleFilter.setPreferredSize(new Dimension(150, 35));

        JButton resetButton = createButton("Reset", new Color(100, 116, 139));

        filters.add(new JLabel("Search:"));
        filters.add(searchField);
        filters.add(new JLabel("Role:"));
        filters.add(roleFilter);
        filters.add(resetButton);

        JButton addButton = createButton("+ Add User", PRIMARY);

        addButton.addActionListener(e -> addUser());

        searchField.getDocument().addDocumentListener(
                new javax.swing.event.DocumentListener() {

                    public void insertUpdate(javax.swing.event.DocumentEvent e) {
                        applyFilters();
                    }

                    public void removeUpdate(javax.swing.event.DocumentEvent e) {
                        applyFilters();
                    }

                    public void changedUpdate(javax.swing.event.DocumentEvent e) {
                        applyFilters();
                    }
                }
        );

        roleFilter.addActionListener(e -> applyFilters());

        resetButton.addActionListener(e -> {
            searchField.setText("");
            roleFilter.setSelectedIndex(0);
            applyFilters();
        });

        toolbar.add(filters, BorderLayout.CENTER);
        toolbar.add(addButton, BorderLayout.EAST);

        return toolbar;
    }

    // TABLE
    private JPanel buildTable() {

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(WHITE);
        panel.setBorder(
                BorderFactory.createLineBorder(new Color(226, 232, 240))
        );

        String[] columns = {
                "User ID",
                "Username",
                "Employee ID",
                "Full Name",
                "Email",
                "Role",
                "Status"
        };

        model = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(model);
        table.setRowHeight(38);
        table.setFont(new Font("SansSerif", Font.PLAIN, 12));
        table.getTableHeader().setFont(
                new Font("SansSerif", Font.BOLD, 12)
        );
        table.getTableHeader().setBackground(
                new Color(248, 250, 252)
        );
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setAutoCreateRowSorter(true);

        sorter = new TableRowSorter<>(model);
        table.setRowSorter(sorter);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());

        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    // ACTION BUTTONS
    private JPanel buildActions() {

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 5));
        actions.setOpaque(false);

        JButton editButton = createButton("Edit User", PRIMARY);
        JButton statusButton = createButton("Activate / Deactivate", GREEN);

        editButton.addActionListener(e -> editUser());
        statusButton.addActionListener(e -> toggleStatus());

        actions.add(editButton);
        actions.add(statusButton);

        return actions;
    }

    // DEMO USERS
    private void loadDemoUsers() {

        model.addRow(new Object[]{
                "USR-001", "admin", "EMP-001",
                "System Administrator", "admin@example.com",
                "Admin", "Active"
        });

        model.addRow(new Object[]{
                "USR-002", "hr.manager", "EMP-002",
                "Sara Mansouri", "sara@example.com",
                "HR", "Active"
        });

        model.addRow(new Object[]{
                "USR-003", "manager.it", "EMP-003",
                "Ahmed Benali", "ahmed@example.com",
                "Manager", "Active"
        });

        model.addRow(new Object[]{
                "USR-004", "employee01", "EMP-004",
                "Amira Haddad", "amira@example.com",
                "Employee", "Active"
        });

        model.addRow(new Object[]{
                "USR-005", "employee02", "EMP-005",
                "Yacine Boudiaf", "yacine@example.com",
                "Employee", "Inactive"
        });
    }

    // ADD USER
    private void addUser() {

        JTextField username = new JTextField();
        JTextField employeeId = new JTextField();
        JTextField fullName = new JTextField();
        JTextField email = new JTextField();

        JComboBox<String> role = new JComboBox<>(
                new String[]{"Admin", "HR", "Manager", "Employee"}
        );

        Object[] fields = {
                "Username:", username,
                "Employee ID:", employeeId,
                "Full Name:", fullName,
                "Email:", email,
                "Role:", role
        };

        int result = JOptionPane.showConfirmDialog(
                this,
                fields,
                "Add New User",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (result != JOptionPane.OK_OPTION) {
            return;
        }

        String user = username.getText().trim();
        String empId = employeeId.getText().trim();
        String name = fullName.getText().trim();
        String mail = email.getText().trim();

        if (user.isEmpty() || empId.isEmpty()
                || name.isEmpty() || mail.isEmpty()) {

            showMessage("Please fill in all fields.");
            return;
        }

        if (!mail.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            showMessage("Please enter a valid email address.");
            return;
        }

        if (usernameExists(user)) {
            showMessage("This username already exists.");
            return;
        }

        String userId = String.format("USR-%03d", model.getRowCount() + 1);

        model.addRow(new Object[]{
                userId,
                user,
                empId,
                name,
                mail,
                role.getSelectedItem(),
                "Active"
        });

        showMessage("User added successfully.");
    }

    // EDIT USER
    private void editUser() {

        int selectedRow = table.getSelectedRow();

        if (selectedRow == -1) {
            showMessage("Please select a user first.");
            return;
        }

        int row = table.convertRowIndexToModel(selectedRow);

        JTextField username = new JTextField(
                model.getValueAt(row, 1).toString()
        );

        JTextField employeeId = new JTextField(
                model.getValueAt(row, 2).toString()
        );

        JTextField fullName = new JTextField(
                model.getValueAt(row, 3).toString()
        );

        JTextField email = new JTextField(
                model.getValueAt(row, 4).toString()
        );

        JComboBox<String> role = new JComboBox<>(
                new String[]{"Admin", "HR", "Manager", "Employee"}
        );

        role.setSelectedItem(model.getValueAt(row, 5).toString());

        Object[] fields = {
                "Username:", username,
                "Employee ID:", employeeId,
                "Full Name:", fullName,
                "Email:", email,
                "Role:", role
        };

        int result = JOptionPane.showConfirmDialog(
                this,
                fields,
                "Edit User",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (result != JOptionPane.OK_OPTION) {
            return;
        }

        String user = username.getText().trim();
        String empId = employeeId.getText().trim();
        String name = fullName.getText().trim();
        String mail = email.getText().trim();

        if (user.isEmpty() || empId.isEmpty()
                || name.isEmpty() || mail.isEmpty()) {

            showMessage("Please fill in all fields.");
            return;
        }

        if (!mail.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            showMessage("Please enter a valid email address.");
            return;
        }

        if (usernameExistsForOtherRow(user, row)) {
            showMessage("This username already exists.");
            return;
        }

        model.setValueAt(user, row, 1);
        model.setValueAt(empId, row, 2);
        model.setValueAt(name, row, 3);
        model.setValueAt(mail, row, 4);
        model.setValueAt(role.getSelectedItem(), row, 5);

        showMessage("User updated successfully.");
    }

    // ACTIVATE / DEACTIVATE
    private void toggleStatus() {

        int selectedRow = table.getSelectedRow();

        if (selectedRow == -1) {
            showMessage("Please select a user first.");
            return;
        }

        int row = table.convertRowIndexToModel(selectedRow);

        String currentStatus = model.getValueAt(row, 6).toString();

        String newStatus = currentStatus.equals("Active")
                ? "Inactive"
                : "Active";

        int result = JOptionPane.showConfirmDialog(
                this,
                "Change account status to " + newStatus + "?",
                "Confirm Status Change",
                JOptionPane.YES_NO_OPTION
        );

        if (result == JOptionPane.YES_OPTION) {
            model.setValueAt(newStatus, row, 6);
            showMessage("Account status updated.");
        }
    }

    // FILTERS
    private void applyFilters() {

        String search = searchField.getText().trim();
        String selectedRole = roleFilter.getSelectedItem().toString();

        RowFilter<DefaultTableModel, Integer> searchFilter =
                search.isEmpty()
                        ? null
                        : RowFilter.regexFilter(
                                "(?i)" + java.util.regex.Pattern.quote(search)
                        );

        RowFilter<DefaultTableModel, Integer> roleRowFilter =
                selectedRole.equals("All Roles")
                        ? null
                        : RowFilter.regexFilter(
                                "^" + java.util.regex.Pattern.quote(selectedRole) + "$",
                                5
                        );

        if (searchFilter != null && roleRowFilter != null) {
            sorter.setRowFilter(
                    RowFilter.andFilter(
                            java.util.Arrays.asList(searchFilter, roleRowFilter)
                    )
            );
        } else if (searchFilter != null) {
            sorter.setRowFilter(searchFilter);
        } else {
            sorter.setRowFilter(roleRowFilter);
        }
    }

    // VALIDATION HELPERS
    private boolean usernameExists(String username) {

        for (int i = 0; i < model.getRowCount(); i++) {
            if (model.getValueAt(i, 1).toString()
                    .equalsIgnoreCase(username)) {
                return true;
            }
        }

        return false;
    }

    private boolean usernameExistsForOtherRow(
            String username,
            int currentRow
    ) {

        for (int i = 0; i < model.getRowCount(); i++) {

            if (i != currentRow &&
                    model.getValueAt(i, 1).toString()
                            .equalsIgnoreCase(username)) {
                return true;
            }
        }

        return false;
    }

    // BUTTON DESIGN
    private JButton createButton(String text, Color color) {

        JButton button = new JButton(text);

        button.setFont(new Font("SansSerif", Font.BOLD, 12));
        button.setForeground(WHITE);
        button.setBackground(color);
        button.setFocusPainted(false);
        button.setBorder(new EmptyBorder(10, 16, 10, 16));
        button.setCursor(
                Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
        );

        return button;
    }

    private void showMessage(String message) {
        JOptionPane.showMessageDialog(this, message);
    }
}
