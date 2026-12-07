CREATE DATABASE IF NOT EXISTS student_db;
USE student_db;

CREATE TABLE IF NOT EXISTS users (
    user_id   INT AUTO_INCREMENT PRIMARY KEY,
    username  VARCHAR(50)  NOT NULL UNIQUE,
    email     VARCHAR(100) NOT NULL UNIQUE,
    password  VARCHAR(255) NOT NULL
);

CREATE TABLE IF NOT EXISTS students (
    student_id      INT AUTO_INCREMENT PRIMARY KEY,
    name            VARCHAR(100) NOT NULL,
    email           VARCHAR(100) NOT NULL UNIQUE,
    course          VARCHAR(100) NOT NULL,
    phone           VARCHAR(20)  NOT NULL,
    enrollment_date DATE         NOT NULL
);

INSERT INTO students (name, email, course, phone, enrollment_date) VALUES
 ('Aarav Sharma', 'aarav@example.com', 'Java Full Stack', '9876543210', '2026-01-10'),
 ('Priya Singh',  'priya@example.com', 'Data Science',    '9123456780', '2026-02-05'),
 ('Rohan Verma',  'rohan@example.com', 'Java Full Stack', '9988776655', '2026-03-15');
