package com.attendance.hr.ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class EmployeePanel extends JPanel {

    private JTable table;
    private DefaultTableModel model;
    private TableRowSorter<DefaultTableModel> sorter;

    private JTextField searchField;
    private JComboBox<String> departmentFilter;

    public EmployeePanel() {

        setLayout(new BorderLayout(15, 15));
        setBackground(new Color(245, 247, 250));

        // TITLE
        JLabel title = new JLabel("Employee Management");
        title.setFont(new Font("SansSerif", Font.BOLD, 25));
        title.setBorder(BorderFactory.createEmptyBorder(20, 20, 10, 20));

        add(title, BorderLayout.NORTH);

        // TABLE
        String[] columns = {
                "Employee ID",
                "First Name",
                "Last Name",
                "Email",
                "Department",
                "Position",
                "Status"
        };

        model = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        // DEMO EMPLOYEES
        model.addRow(new Object[]{
                "EMP-001", "Ahmed", "Benali",
                "ahmed@gmail.com", "IT", "Developer", "Active"
        });

        model.addRow(new Object[]{
                "EMP-002", "Sara", "Mansouri",
                "sara@gmail.com", "HR", "HR Assistant", "Active"
        });

        model.addRow(new Object[]{
                "EMP-003", "Yacine", "Khelifi",
                "yacine@gmail.com", "Finance", "Accountant", "Active"
        });

        model.addRow(new Object[]{
                "EMP-004", "Amira", "Bouzid",
                "amira@gmail.com", "Sales", "Sales Manager", "Inactive"
        });

        model.addRow(new Object[]{
                "EMP-005", "Mohamed", "Ali",
                "mohamed@gmail.com", "IT", "System Admin", "Active"
        });

        table = new JTable(model);

        table.setRowHeight(35);
        table.setFont(new Font("SansSerif", Font.PLAIN, 13));
        table.getTableHeader().setFont(
                new Font("SansSerif", Font.BOLD, 13)
        );

        table.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        sorter = new TableRowSorter<>(model);
        table.setRowSorter(sorter);

        JScrollPane scrollPane = new JScrollPane(table);

        // SEARCH AND FILTER
        JPanel topPanel = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 10, 10)
        );

        topPanel.setBackground(new Color(245, 247, 250));

        searchField = new JTextField(20);
        searchField.setPreferredSize(new Dimension(180, 35));
        searchField.setToolTipText("Search employees...");

        departmentFilter = new JComboBox<>(
                new String[]{
                        "All Departments",
                        "IT",
                        "HR",
                        "Finance",
                        "Sales"
                }
        );

        departmentFilter.setPreferredSize(
                new Dimension(150, 35)
        );

        topPanel.add(new JLabel("Search:"));
        topPanel.add(searchField);

        topPanel.add(new JLabel("Department:"));
        topPanel.add(departmentFilter);

        // BUTTONS
        JButton addButton = new JButton("Add Employee");
        JButton editButton = new JButton("Edit Employee");
        JButton deleteButton = new JButton("Delete Employee");

        addButton.setPreferredSize(new Dimension(135, 35));
        editButton.setPreferredSize(new Dimension(135, 35));
        deleteButton.setPreferredSize(new Dimension(145, 35));

        addButton.addActionListener(
                e -> showAddEmployeeDialog()
        );

        editButton.addActionListener(
                e -> editSelectedEmployee()
        );

        deleteButton.addActionListener(
                e -> deleteSelectedEmployee()
        );

        topPanel.add(addButton);
        topPanel.add(editButton);
        topPanel.add(deleteButton);

        // SEARCH LISTENER
        searchField.getDocument().addDocumentListener(
                new DocumentListener() {

                    @Override
                    public void insertUpdate(DocumentEvent e) {
                        filterEmployees();
                    }

                    @Override
                    public void removeUpdate(DocumentEvent e) {
                        filterEmployees();
                    }

                    @Override
                    public void changedUpdate(DocumentEvent e) {
                        filterEmployees();
                    }
                }
        );

        // DEPARTMENT FILTER
        departmentFilter.addActionListener(
                e -> filterEmployees()
        );

        // MAIN LAYOUT
        JPanel centerPanel = new JPanel(new BorderLayout(10, 10));
        centerPanel.setBackground(new Color(245, 247, 250));

        centerPanel.setBorder(
                BorderFactory.createEmptyBorder(0, 20, 20, 20)
        );

        centerPanel.add(topPanel, BorderLayout.NORTH);
        centerPanel.add(scrollPane, BorderLayout.CENTER);

        add(centerPanel, BorderLayout.CENTER);
    }

    // SEARCH AND FILTER
    private void filterEmployees() {

        String searchText = searchField.getText().trim();

        String department =
                departmentFilter.getSelectedItem().toString();

        RowFilter<DefaultTableModel, Integer> searchFilter = null;
        RowFilter<DefaultTableModel, Integer> deptFilter = null;

        if (!searchText.isEmpty()) {
            searchFilter = RowFilter.regexFilter(
                    "(?i)" + Pattern.quote(searchText)
            );
        }

        if (!department.equals("All Departments")) {
            deptFilter = RowFilter.regexFilter(
                    "^" + Pattern.quote(department) + "$",
                    4
            );
        }

        List<RowFilter<DefaultTableModel, Integer>> filters =
                new ArrayList<>();

        if (searchFilter != null) {
            filters.add(searchFilter);
        }

        if (deptFilter != null) {
            filters.add(deptFilter);
        }

        if (filters.isEmpty()) {
            sorter.setRowFilter(null);
        } else {
            sorter.setRowFilter(RowFilter.andFilter(filters));
        }
    }

    // ADD EMPLOYEE
    private void showAddEmployeeDialog() {

        JTextField idField = new JTextField();
        JTextField firstNameField = new JTextField();
        JTextField lastNameField = new JTextField();
        JTextField emailField = new JTextField();
        JTextField positionField = new JTextField();

        JComboBox<String> departmentBox = new JComboBox<>(
                new String[]{"IT", "HR", "Finance", "Sales"}
        );

        JComboBox<String> statusBox = new JComboBox<>(
                new String[]{"Active", "Inactive"}
        );

        Object[] fields = {
                "Employee ID:", idField,
                "First Name:", firstNameField,
                "Last Name:", lastNameField,
                "Email:", emailField,
                "Department:", departmentBox,
                "Position:", positionField,
                "Status:", statusBox
        };

        int result = JOptionPane.showConfirmDialog(
                this,
                fields,
                "Add New Employee",
                JOptionPane.OK_CANCEL_OPTION
        );

        if (result == JOptionPane.OK_OPTION) {

            String id = idField.getText().trim();
            String firstName = firstNameField.getText().trim();
            String lastName = lastNameField.getText().trim();
            String email = emailField.getText().trim();
            String position = positionField.getText().trim();

            if (id.isEmpty() || firstName.isEmpty()
                    || lastName.isEmpty() || email.isEmpty()
                    || position.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please fill in all fields."
                );
                return;
            }

            if (!isValidEmail(email)) {
                JOptionPane.showMessageDialog(
                        this,
                        "Please enter a valid email address."
                );
                return;
            }

            if (employeeIdExists(id, -1)) {
                JOptionPane.showMessageDialog(
                        this,
                        "This Employee ID already exists."
                );
                return;
            }

            model.addRow(new Object[]{
                    id,
                    firstName,
                    lastName,
                    email,
                    departmentBox.getSelectedItem(),
                    position,
                    statusBox.getSelectedItem()
            });

            searchField.setText("");
            departmentFilter.setSelectedIndex(0);

            JOptionPane.showMessageDialog(
                    this,
                    "Employee added successfully!"
            );
        }
    }

    // EDIT EMPLOYEE
    private void editSelectedEmployee() {

        int selectedRow = table.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please select an employee first."
            );
            return;
        }

        selectedRow = table.convertRowIndexToModel(selectedRow);

        String id = model.getValueAt(selectedRow, 0).toString();
        String firstName = model.getValueAt(selectedRow, 1).toString();
        String lastName = model.getValueAt(selectedRow, 2).toString();
        String email = model.getValueAt(selectedRow, 3).toString();
        String department = model.getValueAt(selectedRow, 4).toString();
        String position = model.getValueAt(selectedRow, 5).toString();
        String status = model.getValueAt(selectedRow, 6).toString();

        JTextField firstNameField = new JTextField(firstName);
        JTextField lastNameField = new JTextField(lastName);
        JTextField emailField = new JTextField(email);
        JTextField positionField = new JTextField(position);

        JComboBox<String> departmentBox = new JComboBox<>(
                new String[]{"IT", "HR", "Finance", "Sales"}
        );

        departmentBox.setSelectedItem(department);

        JComboBox<String> statusBox = new JComboBox<>(
                new String[]{"Active", "Inactive"}
        );

        statusBox.setSelectedItem(status);

        Object[] fields = {
                "Employee ID:", id,
                "First Name:", firstNameField,
                "Last Name:", lastNameField,
                "Email:", emailField,
                "Department:", departmentBox,
                "Position:", positionField,
                "Status:", statusBox
        };

        int result = JOptionPane.showConfirmDialog(
                this,
                fields,
                "Edit Employee",
                JOptionPane.OK_CANCEL_OPTION
        );

        if (result == JOptionPane.OK_OPTION) {

            String newFirstName = firstNameField.getText().trim();
            String newLastName = lastNameField.getText().trim();
            String newEmail = emailField.getText().trim();
            String newPosition = positionField.getText().trim();

            if (newFirstName.isEmpty() || newLastName.isEmpty()
                    || newEmail.isEmpty() || newPosition.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please fill in all fields."
                );
                return;
            }

            if (!isValidEmail(newEmail)) {
                JOptionPane.showMessageDialog(
                        this,
                        "Please enter a valid email address."
                );
                return;
            }

            model.setValueAt(newFirstName, selectedRow, 1);
            model.setValueAt(newLastName, selectedRow, 2);
            model.setValueAt(newEmail, selectedRow, 3);
            model.setValueAt(departmentBox.getSelectedItem(), selectedRow, 4);
            model.setValueAt(newPosition, selectedRow, 5);
            model.setValueAt(statusBox.getSelectedItem(), selectedRow, 6);

            JOptionPane.showMessageDialog(
                    this,
                    "Employee updated successfully!"
            );
        }
    }

    // DELETE EMPLOYEE
    private void deleteSelectedEmployee() {

        int selectedRow = table.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please select an employee first."
            );
            return;
        }

        selectedRow = table.convertRowIndexToModel(selectedRow);

        String employeeId =
                model.getValueAt(selectedRow, 0).toString();

        String employeeName =
                model.getValueAt(selectedRow, 1).toString()
                + " "
                + model.getValueAt(selectedRow, 2).toString();

        int confirmation = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete "
                        + employeeName + " (" + employeeId + ")?",
                "Confirm Employee Deletion",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (confirmation == JOptionPane.YES_OPTION) {

            model.removeRow(selectedRow);

            JOptionPane.showMessageDialog(
                    this,
                    "Employee deleted successfully!"
            );
        }
    }

    // EMAIL VALIDATION
    private boolean isValidEmail(String email) {

        return email.matches(
                "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$"
        );
    }

    // CHECK DUPLICATE EMPLOYEE ID
    private boolean employeeIdExists(String id, int excludedRow) {

        for (int i = 0; i < model.getRowCount(); i++) {

            if (i == excludedRow) {
                continue;
            }

            String existingId =
                    model.getValueAt(i, 0).toString();

            if (existingId.equalsIgnoreCase(id)) {
                return true;
            }
        }

        return false;
    }
}