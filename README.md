# Student Management System with MySQL (Java JDBC)

## Overview
This project is a Java JDBC application that demonstrates how to connect to a MySQL database and perform basic student record management operations.

## Files
- Student.java
- StudentDAO.java
- StudentDatabaseConnection.java
- StudentConnectionTest.java
- StudentInsertMain.java
- StudentDisplayMain.java
- StudentSearchUpdateMain.java

## Technologies
- Java
- JDBC
- MySQL

## Features
- Database connection testing
- Insert student records
- Display all students
- Search student by ID
- Update student marks

## Database Setup

```sql
CREATE DATABASE oop_lab_08;

USE oop_lab_08;

CREATE TABLE students (
    student_id INT PRIMARY KEY,
    student_name VARCHAR(100),
    mark INT
);
```

## How to Run
1. Configure MySQL credentials in `StudentDatabaseConnection.java`.
2. Compile the project.
3. Run:
   - StudentConnectionTest.java
   - StudentInsertMain.java
   - StudentDisplayMain.java
   - StudentSearchUpdateMain.java

## Learning Outcomes
- JDBC connectivity
- SQL integration with Java
- CRUD operations
- Object-Oriented Programming concepts
