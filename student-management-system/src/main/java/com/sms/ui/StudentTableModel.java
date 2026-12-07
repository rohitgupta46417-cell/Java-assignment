package com.sms.ui;

import com.sms.model.Student;

import javax.swing.table.AbstractTableModel;
import java.util.ArrayList;
import java.util.List;

public class StudentTableModel extends AbstractTableModel {

    private static final String[] COLS =
            {"ID", "Name", "Email", "Course", "Phone", "Enrollment Date"};
    private List<Student> data = new ArrayList<>();

    public void setStudents(List<Student> students) {
        this.data = students;
        fireTableDataChanged();
    }

    public Student getStudentAt(int row) {
        return data.get(row);
    }

    @Override public int getRowCount() { return data.size(); }
    @Override public int getColumnCount() { return COLS.length; }
    @Override public String getColumnName(int c) { return COLS[c]; }

    @Override
    public Object getValueAt(int r, int c) {
        Student s = data.get(r);
        switch (c) {
            case 0: return s.getStudentId();
            case 1: return s.getName();
            case 2: return s.getEmail();
            case 3: return s.getCourse();
            case 4: return s.getPhone();
            default: return s.getEnrollmentDate().toString();
        }
    }
}
