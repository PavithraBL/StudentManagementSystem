## Student Management System

A Java-based Student Management System connected to a MySQL database using JDBC.

This project allows users to manage student records through a simple menu-driven console application.


## Features

- Add new students
- Display all student records
- Update student marks
- Delete student records
- Validate student age and marks
- Validate email format
- Prevent duplicate email addresses
- Store student data in MySQL database


## Technologies Used

- Java 21
- MySQL 8.0
- JDBC (Java Database Connectivity)
- MySQL Connector/J 26.10.0
- Visual Studio Code


## Database Setup

1. Open MySQL.
2. Create the database:

  ```sql
  CREATE DATABASE student_id;
  ```

3. Select the database:

  ```sql
  USE student_id;
  ```

4. Create the student table:

   ```sql
   CREATE TABLE student (
       id INT PRIMARY KEY AUTO_INCREMENT,
       name VARCHAR(50) NOT NULL,
       age INT DEFAULT 18,
       marks INT,
       email VARCHAR(100) UNIQUE
   );
   ```


## How to Run

1. Clone or download this repository.
2. Open the project in Visual Studio Code.
3. Make sure MySQL Server is running.
4. Add MySQL Connector/J to the project's `lib` folder.
5. Update the database username and password in `DBConnection.java`.
6. Run `Main.java`.


Project Status: Completed.



