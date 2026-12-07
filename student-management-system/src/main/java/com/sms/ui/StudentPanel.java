package com.sms.ui;

import com.sms.model.Student;
import com.sms.service.StudentService;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridBagLayout;
import java.sql.SQLException;
import java.time.LocalDate;

public class StudentPanel extends JPanel {

    private final StudentService service = new StudentService();
    private final StudentTableModel tableModel = new StudentTableModel();
    private final JTable table = new JTable(tableModel);

    private final JTextField idField = new JTextField(10);
    private final JTextField nameField = new JTextField(20);
    private final JTextField emailField = new JTextField(20);
    private final JTextField courseField = new JTextField(20);
    private final JTextField phoneField = new JTextField(20);
    private final JTextField dateField = new JTextField(20);

    public StudentPanel() {
        super(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(8, 12, 12, 12));

        idField.setEditable(false);
        idField.setToolTipText("Auto-generated");
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setAutoCreateRowSorter(true);
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && table.getSelectedRow() >= 0) {
                fillForm(tableModel.getStudentAt(
                        table.convertRowIndexToModel(table.getSelectedRow())));
            }
        });

        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createTitledBorder("Student Details"));
        UIUtil.addRow(form, 0, "Student ID:", idField);
        UIUtil.addRow(form, 1, "Name:", nameField);
        UIUtil.addRow(form, 2, "Email:", emailField);
        UIUtil.addRow(form, 3, "Course:", courseField);
        UIUtil.addRow(form, 4, "Phone:", phoneField);
        UIUtil.addRow(form, 5, "Enrollment (yyyy-MM-dd):", dateField);

        JButton addBtn = new JButton("Add");
        JButton updateBtn = new JButton("Update");
        JButton deleteBtn = new JButton("Delete");
        JButton clearBtn = new JButton("Clear");
        JButton refreshBtn = new JButton("Refresh");
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 8));
        buttons.add(addBtn);
        buttons.add(updateBtn);
        buttons.add(deleteBtn);
        buttons.add(clearBtn);
        buttons.add(refreshBtn);

        addBtn.addActionListener(e -> addStudent());
        updateBtn.addActionListener(e -> updateStudent());
        deleteBtn.addActionListener(e -> deleteStudent());
        clearBtn.addActionListener(e -> clearForm());
        refreshBtn.addActionListener(e -> reload());

        JPanel north = new JPanel(new BorderLayout());
        north.add(form, BorderLayout.CENTER);
        north.add(buttons, BorderLayout.SOUTH);

        add(north, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
        clearForm();
    }

    public void reload() {
        try {
            tableModel.setStudents(service.getAll());
        } catch (SQLException ex) {
            UIUtil.error(this, "Could not load students:\n" + ex.getMessage());
        }
    }

    public void focusForNewStudent() {
        clearForm();
        nameField.requestFocusInWindow();
    }

    private void addStudent() {
        try {
            Student s = service.build(nameField.getText(), emailField.getText(),
                    courseField.getText(), phoneField.getText(), dateField.getText());
            service.add(s);
            UIUtil.info(this, "Student added successfully.");
            clearForm();
            reload();
        } catch (IllegalArgumentException ex) {
            UIUtil.error(this, ex.getMessage());
        } catch (SQLException ex) {
            UIUtil.error(this, "Database error:\n" + ex.getMessage());
        }
    }

    private void updateStudent() {
        if (idField.getText().isEmpty()) {
            UIUtil.error(this, "Select a student from the table first.");
            return;
        }
        try {
            Student s = service.build(nameField.getText(), emailField.getText(),
                    courseField.getText(), phoneField.getText(), dateField.getText());
            s.setStudentId(Integer.parseInt(idField.getText()));
            service.update(s);
            UIUtil.info(this, "Student updated successfully.");
            clearForm();
            reload();
        } catch (IllegalArgumentException ex) {
            UIUtil.error(this, ex.getMessage());
        } catch (SQLException ex) {
            UIUtil.error(this, "Database error:\n" + ex.getMessage());
        }
    }

    private void deleteStudent() {
        if (idField.getText().isEmpty()) {
            UIUtil.error(this, "Select a student from the table first.");
            return;
        }
        int choice = JOptionPane.showConfirmDialog(this,
                "Delete student \"" + nameField.getText() + "\"? This cannot be undone.",
                "Confirm Delete", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if (choice != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            service.delete(Integer.parseInt(idField.getText()));
            UIUtil.info(this, "Student deleted.");
            clearForm();
            reload();
        } catch (IllegalArgumentException ex) {
            UIUtil.error(this, ex.getMessage());
        } catch (SQLException ex) {
            UIUtil.error(this, "Database error:\n" + ex.getMessage());
        }
    }

    private void fillForm(Student s) {
        idField.setText(String.valueOf(s.getStudentId()));
        nameField.setText(s.getName());
        emailField.setText(s.getEmail());
        courseField.setText(s.getCourse());
        phoneField.setText(s.getPhone());
        dateField.setText(s.getEnrollmentDate().toString());
    }

    private void clearForm() {
        table.clearSelection();
        idField.setText("");
        nameField.setText("");
        emailField.setText("");
        courseField.setText("");
        phoneField.setText("");
        dateField.setText(LocalDate.now().toString());
    }
}
