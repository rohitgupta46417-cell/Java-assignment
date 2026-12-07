package com.sms.ui;

import com.sms.model.Student;
import com.sms.service.StudentService;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.sql.SQLException;
import java.util.Collections;
import java.util.List;

public class SearchPanel extends JPanel {

    private final StudentService service = new StudentService();
    private final StudentTableModel tableModel = new StudentTableModel();
    private final JComboBox<String> criteria = new JComboBox<>(new String[]{
            StudentService.BY_ID, StudentService.BY_NAME, StudentService.BY_COURSE});
    private final JTextField keywordField = new JTextField(20);
    private final JLabel resultLabel = new JLabel(" ");

    public SearchPanel() {
        super(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(8, 12, 12, 12));

        JButton searchBtn = new JButton("Search");
        JButton resetBtn = new JButton("Clear");
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 8));
        top.setBorder(BorderFactory.createTitledBorder("Search Students"));
        top.add(new JLabel("Search by:"));
        top.add(criteria);
        top.add(keywordField);
        top.add(searchBtn);
        top.add(resetBtn);

        searchBtn.addActionListener(e -> doSearch());
        keywordField.addActionListener(e -> doSearch());
        resetBtn.addActionListener(e -> {
            keywordField.setText("");
            tableModel.setStudents(Collections.<Student>emptyList());
            resultLabel.setText(" ");
        });

        add(top, BorderLayout.NORTH);
        add(new JScrollPane(new JTable(tableModel)), BorderLayout.CENTER);
        add(resultLabel, BorderLayout.SOUTH);
    }

    private void doSearch() {
        try {
            List<Student> found = service.search((String) criteria.getSelectedItem(),
                    keywordField.getText());
            tableModel.setStudents(found);
            if (found.isEmpty()) {
                resultLabel.setText("No records found.");
                UIUtil.info(this, "No matching student records were found.");
            } else {
                resultLabel.setText(found.size() + " record(s) found.");
            }
        } catch (IllegalArgumentException ex) {
            UIUtil.error(this, ex.getMessage());
        } catch (SQLException ex) {
            UIUtil.error(this, "Database error:\n" + ex.getMessage());
        }
    }
}
