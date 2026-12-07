# Student Management System (Java Swing + JDBC + MySQL)

A desktop application that lets authenticated users perform **CRUD and Search** operations on student records.
Built as per the project's Software Requirements Specification (SRS).

## Features
- User **registration** (username, email, password) with validation and duplicate checks
- **Login** with salted PBKDF2 password hashing (no plain-text passwords)
- **Dashboard** with menu bar: `File` (Logout, Exit) · `Student` (Add Student) · `Search` (Search Student) · `Help` (About)
- **Student CRUD**: add, view in table, update, delete (with confirmation)
- **Search** by Student ID, Name or Course, with a "no records found" message
- SQL injection prevention using `PreparedStatement` everywhere
- Layered architecture: Presentation (Swing) → Business Logic (service) → Data Access (JDBC DAO)

## Tech Stack
Java 8+ · Java Swing · JDBC · MySQL 5.7/8.x · MySQL Connector/J · Maven

## Project Structure
```
student-management-system/
├── pom.xml
├── db.properties.example      # copy to db.properties
├── sql/schema.sql             # database + tables + sample data
└── src/main/java/com/sms/
    ├── Main.java
    ├── db/        DBConnection
    ├── model/     User, Student
    ├── dao/       UserDAO, StudentDAO          (Data Access Layer)
    ├── service/   UserService, StudentService  (Business Logic Layer)
    ├── util/      PasswordUtil, Validator
    └── ui/        LoginFrame, RegisterDialog, DashboardFrame,
                   StudentPanel, SearchPanel, StudentTableModel, UIUtil
```

## Setup & Run
1. **Install** JDK 8+ , Maven and MySQL.
2. **Create the database**:
   ```bash
   mysql -u root -p < sql/schema.sql
   ```
3. **Configure credentials**:
   ```bash
   cp db.properties.example db.properties
   # edit db.properties with your MySQL username/password
   ```
4. **Run**:
   ```bash
   mvn compile exec:java -Dexec.mainClass=com.sms.Main
   ```
   or build a runnable jar and run it from the project folder:
   ```bash
   mvn clean package
   java -jar target/student-management-system-1.0.0.jar
   ```

## How to Use
1. Click **Register**, create an account, then **Login**.
2. Use **Student → Add Student** (or the form on the dashboard) to add records.
3. Click a row in the table to load it into the form, then **Update** or **Delete**.
4. Use **Search → Search Student** to find records by ID, name or course.

## SRS Requirement Mapping
| SRS Section | Implemented in |
|---|---|
| 3.1 Registration | `RegisterDialog`, `UserService.register`, `UserDAO` |
| 3.2 Login | `LoginFrame`, `UserService.login` |
| 3.3 / 3.3.1 Dashboard & Menu Bar | `DashboardFrame` |
| 3.4 Student CRUD | `StudentPanel`, `StudentService`, `StudentDAO` |
| 3.5 Search | `SearchPanel`, `StudentService.search` |
| 5.2 Security (PreparedStatement, auth) | all DAOs, `PasswordUtil` |
| 5.4 Reliability (exception handling) | try/catch + dialogs in every screen |
| 6 Database | `sql/schema.sql` |

## Future Enhancements
Role-based access control · Report generation · Advanced search filters · JavaFX UI

## License
MIT (or as required by your institute)
