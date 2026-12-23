# FixIt – Maintenance Complaint Management System

A Java-based console application designed to manage and track maintenance complaints in colleges, hospitals, hostels, and residential environments.

## About the Project

FixIt is a menu-driven maintenance complaint management system that allows users to raise complaints and enables administrators to manage complaints and their progress.

The application follows an organized package structure using Object-Oriented Programming principles and separates application models, business logic, data handling, and utility functions.

## Features

- User, Admin, and Technician roles.
- Submit and manage maintenance complaints.
- Assign complaint priorities.
- Track complaint statuses.
- Organize complaint-related operations.
- Repository-based complaint management.
- File-based complaint repository implementation.

## Technologies Used

- **Programming Language:** Java
- **Concepts:** Object-Oriented Programming (OOP)
- **Collections:** Java Collections Framework
- **Data Handling:** Repository pattern and file-based repository
- **Input Handling:** Scanner / Input Utility
- **IDE:** Eclipse

## Project Structure

```text
FixIt/
├── src/
│   ├── com.fixit/
│   │   └── Main.java
│   │
│   ├── com.fixit.model/
│   │   ├── Admin.java
│   │   ├── Complaint.java
│   │   ├── ComplaintStatus.java
│   │   ├── Person.java
│   │   ├── Priority.java
│   │   ├── Technician.java
│   │   └── User.java
│   │
│   ├── com.fixit.repository/
│   │   ├── ComplaintRepository.java
│   │   └── FileComplaintRepository.java
│   │
│   ├── com.fixit.service/
│   │   └── ComplaintService.java
│   │
│   └── com.fixit.util/
│       └── InputUtil.java
│
├── module-info.java
└── README.md
```

## Package Responsibilities

### 1. Main Package
- `Main.java` – Entry point of the application and menu-driven interaction.

### 2. Model Package
Contains the classes representing application entities and their properties.

- `Person.java` – Common parent class.
- `User.java` – Represents a user.
- `Admin.java` – Represents an administrator.
- `Technician.java` – Represents a technician.
- `Complaint.java` – Represents a maintenance complaint.
- `ComplaintStatus.java` – Defines complaint status values.
- `Priority.java` – Defines complaint priority levels.

### 3. Repository Package
Responsible for complaint data access.

- `ComplaintRepository.java` – Defines complaint repository operations.
- `FileComplaintRepository.java` – Provides a file-based repository implementation.

### 4. Service Package
- `ComplaintService.java` – Handles complaint-related business operations.

### 5. Utility Package
- `InputUtil.java` – Handles reusable input-related operations.

## Object-Oriented Programming Concepts

| Concept | Implementation |
|---|---|
| Encapsulation | Private fields and controlled access through methods |
| Inheritance | User, Admin, and Technician share the Person parent class |
| Abstraction | Abstract classes or interfaces where implemented |
| Polymorphism | Method overriding and interface-based implementations where implemented |

## How to Run

1. Clone the repository:

   ```bash
   git clone https://github.com/YOUR_USERNAME/FixIt-Maintenance-Management-System.git
   ```

2. Open Eclipse IDE.
3. Import the project as an Existing Project into Workspace.
4. Ensure the required JDK is configured.
5. Open `Main.java`.
6. Run as Java Application.

## Learning Outcomes

- Practical application of Core Java and OOP.
- Understanding class relationships and inheritance.
- Organizing Java applications using packages.
- Separating business logic from data access.
- Working with repository and service layers.
- Understanding file-based data handling.

## Future Enhancements

- Database integration using MySQL and JDBC.
- Graphical user interface.
- Web-based complaint management.
- Enhanced authentication and authorization.

---

**Developed by Abhishek**

B.Tech – Artificial Intelligence and Data Science
