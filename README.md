# Task Tracker System

A Java desktop application for managing tasks with a MySQL database backend. Built with Java Swing for the GUI and JDBC for database connectivity.

---

## Features

- **Add** new tasks with a unique ID, title, and status
- **Search** for a task by its ID
- **Update** an existing task's title or status
- **Delete** a task by ID
- **Clear** the form fields with a single click
- Duplicate task ID prevention on insert
- Input validation with user-friendly error dialogs

---

## Project Structure

```
taskttrackerapp/
├── Task.java               # Model class (taskId, taskTitle, status)
├── DatabaseConnection.java # JDBC connection helper
├── TaskDAO.java            # Data Access Object (CRUD operations)
└── TaskFrame.java          # Swing GUI + entry point (main method)
```

---

## Prerequisites

- Java JDK 8 or higher
- MySQL Server 5.7 or higher
- MySQL Connector/J (JDBC driver)

---

## Database Setup

1. Open your MySQL client and create the database:

```sql
CREATE DATABASE oop_lab_08;
USE oop_lab_08;
```

2. Create the `tasks` table:

```sql
CREATE TABLE tasks (
    task_id    INT PRIMARY KEY,
    task_title VARCHAR(255) NOT NULL,
    status     VARCHAR(50)  NOT NULL
);
```

---

## Configuration

Database credentials are defined in `DatabaseConnection.java`:

```java
private static final String URL      = "jdbc:mysql://localhost:3306/oop_lab_08";
private static final String USER     = "root";
private static final String PASSWORD = "";
```

Update `USER` and `PASSWORD` to match your MySQL credentials before compiling.

---

## Compilation & Running

### 1. Download MySQL Connector/J

Download the JDBC driver JAR from [MySQL official site](https://dev.mysql.com/downloads/connector/j/) and place it in the project folder (e.g., `mysql-connector-j-x.x.x.jar`).

### 2. Compile

```bash
javac -cp ".;mysql-connector-j-x.x.x.jar" *.java        # Windows
javac -cp ".:mysql-connector-j-x.x.x.jar" *.java        # macOS/Linux
```

### 3. Run

```bash
java -cp ".;mysql-connector-j-x.x.x.jar" TaskFrame      # Windows
java -cp ".:mysql-connector-j-x.x.x.jar" TaskFrame      # macOS/Linux
```

---

## Usage

| Field       | Description                                      |
|-------------|--------------------------------------------------|
| Task ID     | A unique integer identifier for the task         |
| Task Title  | A short description of the task                  |
| Status      | One of: `Pending`, `In Progress`, `Completed`    |

### Buttons

| Button   | Action                                                    |
|----------|-----------------------------------------------------------|
| Add      | Inserts a new task (fails if the Task ID already exists)  |
| Search   | Looks up a task by ID and fills in the form               |
| Update   | Saves changes to an existing task                         |
| Delete   | Removes a task by ID                                      |
| Clear    | Resets all form fields                                    |

---

## Class Overview

### `Task.java`
Plain model class representing a task record with `taskId`, `taskTitle`, and `status` fields, plus their getters.

### `DatabaseConnection.java`
Provides a static `getConnection()` method that returns a JDBC `Connection` to the MySQL database.

### `TaskDAO.java`
Data Access Object implementing four operations against the `tasks` table: `addTask`, `getTaskById`, `updateTask`, and `deleteTask`. Each method opens its own connection via `DatabaseConnection` and uses `PreparedStatement` to prevent SQL injection.

### `TaskFrame.java`
The main Swing window (`JFrame`). Builds the UI with a `GridLayout`, wires up all button `ActionListener`s, and contains the `main` method that launches the application on the Event Dispatch Thread.

---

## Troubleshooting

**`Communications link failure`** — MySQL is not running, or the host/port in the URL is wrong.

**`Access denied for user 'root'`** — Wrong password in `DatabaseConnection.java`.

**`Table 'oop_lab_08.tasks' doesn't exist`** — Run the `CREATE TABLE` SQL in the Database Setup section.

**`ClassNotFoundException: com.mysql.cj.jdbc.Driver`** — The MySQL Connector JAR is missing from the classpath.
