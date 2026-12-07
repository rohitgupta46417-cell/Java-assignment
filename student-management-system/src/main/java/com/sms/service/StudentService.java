package com.sms.service;

import com.sms.dao.StudentDAO;
import com.sms.model.Student;
import com.sms.util.Validator;

import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.time.LocalDate;
import java.util.List;

public class StudentService {

    public static final String BY_ID = "Student ID";
    public static final String BY_NAME = "Name";
    public static final String BY_COURSE = "Course";

    private final StudentDAO dao = new StudentDAO();

    public Student build(String name, String email, String course, String phone, String date) {
        if (Validator.isBlank(name) || Validator.isBlank(email) || Validator.isBlank(course)
                || Validator.isBlank(phone) || Validator.isBlank(date)) {
            throw new IllegalArgumentException("All fields are mandatory.");
        }
        if (!Validator.isValidEmail(email)) {
            throw new IllegalArgumentException("Please enter a valid email address.");
        }
        if (!Validator.isValidPhone(phone)) {
            throw new IllegalArgumentException("Phone must contain 7-15 digits (optional leading +).");
        }
        LocalDate d = Validator.parseDate(date);
        if (d == null) {
            throw new IllegalArgumentException("Enrollment date must be in yyyy-MM-dd format.");
        }
        Student s = new Student();
        s.setName(name.trim());
        s.setEmail(email.trim());
        s.setCourse(course.trim());
        s.setPhone(phone.trim());
        s.setEnrollmentDate(d);
        return s;
    }

    public void add(Student s) throws SQLException {
        try {
            dao.insert(s);
        } catch (SQLIntegrityConstraintViolationException e) {
            throw new IllegalArgumentException("A student with this email already exists.");
        }
    }

    public void update(Student s) throws SQLException {
        try {
            if (!dao.update(s)) {
                throw new IllegalArgumentException("Student not found. It may have been deleted.");
            }
        } catch (SQLIntegrityConstraintViolationException e) {
            throw new IllegalArgumentException("Another student already uses this email.");
        }
    }

    public void delete(int id) throws SQLException {
        if (!dao.delete(id)) {
            throw new IllegalArgumentException("Student not found. It may have been deleted.");
        }
    }

    public List<Student> getAll() throws SQLException {
        return dao.findAll();
    }

    public List<Student> search(String criterion, String keyword) throws SQLException {
        if (Validator.isBlank(keyword)) {
            throw new IllegalArgumentException("Please enter a search value.");
        }
        keyword = keyword.trim();
        if (BY_ID.equals(criterion)) {
            try {
                return dao.searchById(Integer.parseInt(keyword));
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Student ID must be a number.");
            }
        } else if (BY_NAME.equals(criterion)) {
            return dao.searchByName(keyword);
        } else if (BY_COURSE.equals(criterion)) {
            return dao.searchByCourse(keyword);
        }
        throw new IllegalArgumentException("Unknown search criterion.");
    }
}
