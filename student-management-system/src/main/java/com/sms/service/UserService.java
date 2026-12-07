package com.sms.service;

import com.sms.dao.UserDAO;
import com.sms.model.User;
import com.sms.util.PasswordUtil;
import com.sms.util.Validator;

import java.sql.SQLException;

public class UserService {

    private final UserDAO userDAO = new UserDAO();

    public void register(String username, String email, String password, String confirm)
            throws SQLException {
        if (Validator.isBlank(username) || Validator.isBlank(email)
                || Validator.isBlank(password) || Validator.isBlank(confirm)) {
            throw new IllegalArgumentException("All fields are mandatory.");
        }
        username = username.trim();
        email = email.trim();
        if (username.length() < 3) {
            throw new IllegalArgumentException("Username must be at least 3 characters.");
        }
        if (!Validator.isValidEmail(email)) {
            throw new IllegalArgumentException("Please enter a valid email address.");
        }
        if (password.length() < 6) {
            throw new IllegalArgumentException("Password must be at least 6 characters.");
        }
        if (!password.equals(confirm)) {
            throw new IllegalArgumentException("Passwords do not match.");
        }
        if (userDAO.exists(username, email)) {
            throw new IllegalArgumentException("Username or email is already registered.");
        }
        userDAO.insert(new User(username, email, PasswordUtil.hash(password)));
    }

    public User login(String username, String password) throws SQLException {
        if (Validator.isBlank(username) || Validator.isBlank(password)) {
            throw new IllegalArgumentException("Please enter username and password.");
        }
        User user = userDAO.findByUsername(username.trim());
        if (user != null && PasswordUtil.verify(password, user.getPassword())) {
            return user;
        }
        return null;
    }
}
