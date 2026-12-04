# Employee Record Management System

A console-based Java application demonstrating the Java Collections Framework through practical employee record operations.

## Features
- Add, update, delete and search employee records
- Display all employees
- Prevent duplicate employee IDs
- Validate user input
- Fast employee lookup by ID using `HashMap`
- Use `ArrayList` for ordered employee records and `HashSet` for unique IDs

## Collections Used

| Collection | Purpose |
|---|---|
| `ArrayList<Employee>` | Maintains the employee list |
| `HashSet<Integer>` | Ensures employee IDs remain unique |
| `HashMap<Integer, Employee>` | Provides efficient ID-based retrieval |

## Project Structure
```
Employee-Record-Management/
├── src/
│   ├── Employee.java
│   ├── EmployeeManager.java
│   └── Main.java
├── README.md
└── .gitignore
```

## Requirements
- Java JDK 8 or later
- Terminal / Command Prompt or an IDE such as IntelliJ IDEA, Eclipse, or VS Code

## Run the Project

From the repository root:

```bash
javac -d out src/*.java
java -cp out Main
```

## Menu
1. Add employee
2. Update employee
3. Delete employee
4. Search employee by ID
5. Display all employees
6. Exit

## Learning Outcomes
- Understand the differences between List, Set and Map
- Practice CRUD operations in Java
- Use a Map for efficient key-based lookup
- Organize a small Java application into separate classes

## License
For educational and learning purposes.
