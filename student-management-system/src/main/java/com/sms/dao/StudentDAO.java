package com.sms.dao;

import com.sms.db.DBConnection;
import com.sms.model.Student;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {

    private static final String COLUMNS =
            "student_id, name, email, course, phone, enrollment_date";

    public void insert(Student s) throws SQLException {
        String sql = "INSERT INTO students (name, email, course, phone, enrollment_date) "
                + "VALUES (?, ?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, s.getName());
            ps.setString(2, s.getEmail());
            ps.setString(3, s.getCourse());
            ps.setString(4, s.getPhone());
            ps.setDate(5, Date.valueOf(s.getEnrollmentDate()));
            ps.executeUpdate();
        }
    }

    public boolean update(Student s) throws SQLException {
        String sql = "UPDATE students SET name=?, email=?, course=?, phone=?, "
                + "enrollment_date=? WHERE student_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, s.getName());
            ps.setString(2, s.getEmail());
            ps.setString(3, s.getCourse());
            ps.setString(4, s.getPhone());
            ps.setDate(5, Date.valueOf(s.getEnrollmentDate()));
            ps.setInt(6, s.getStudentId());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean delete(int studentId) throws SQLException {
        String sql = "DELETE FROM students WHERE student_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, studentId);
            return ps.executeUpdate() > 0;
        }
    }

    public List<Student> findAll() throws SQLException {
        String sql = "SELECT " + COLUMNS + " FROM students ORDER BY student_id";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            return readAll(rs);
        }
    }

    public List<Student> searchById(int id) throws SQLException {
        return query("SELECT " + COLUMNS + " FROM students WHERE student_id = ?", id, null);
    }

    public List<Student> searchByName(String keyword) throws SQLException {
        return query("SELECT " + COLUMNS + " FROM students WHERE name LIKE ? ORDER BY student_id",
                null, "%" + keyword + "%");
    }

    public List<Student> searchByCourse(String keyword) throws SQLException {
        return query("SELECT " + COLUMNS + " FROM students WHERE course LIKE ? ORDER BY student_id",
                null, "%" + keyword + "%");
    }

    private List<Student> query(String sql, Integer intParam, String strParam) throws SQLException {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            if (intParam != null) {
                ps.setInt(1, intParam);
            } else {
                ps.setString(1, strParam);
            }
            try (ResultSet rs = ps.executeQuery()) {
                return readAll(rs);
            }
        }
    }

    private List<Student> readAll(ResultSet rs) throws SQLException {
        List<Student> list = new ArrayList<>();
        while (rs.next()) {
            list.add(new Student(
                    rs.getInt("student_id"),
                    rs.getString("name"),
                    rs.getString("email"),
                    rs.getString("course"),
                    rs.getString("phone"),
                    rs.getDate("enrollment_date").toLocalDate()));
        }
        return list;
    }
}
