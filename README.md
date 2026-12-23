# FixIt – Smart Complaint & Maintenance Management System

A Core Java console application for submitting, assigning, tracking and resolving maintenance complaints in hostels, apartments, colleges or offices.

## Features
- User registration and login
- Admin and technician demo accounts
- Submit complaints with category and priority
- Track complaints and view complaint history
- Admin assigns complaints to a technician
- Technician updates status and resolution remarks
- Summary report for complaint statuses
- File-based persistence using `data/complaints.txt`
- Layered design: model, service, repository and utility packages

## Requirements
- JDK 17 or later
- Eclipse, IntelliJ IDEA or command line

## Run in Eclipse
1. Extract the ZIP.
2. In Eclipse, choose **File → Import → Existing Projects into Workspace** (or create a Java project and copy the `src` folder).
3. Ensure the project uses JDK 17 or later.
4. Run `com.fixit.Main`.

## Run from command line
From the `FixIt` project folder:

```bash
javac -d out src/com/fixit/model/*.java src/com/fixit/repository/*.java src/com/fixit/service/*.java src/com/fixit/util/*.java src/com/fixit/Main.java
java -cp out com.fixit.Main
```

## Demo accounts
- Admin: `admin@fixit.com` / `admin123`
- Technician: `tech@fixit.com` / `tech123`
- Register a user from the start menu to test user features.

## Data storage
Complaints are saved in `data/complaints.txt` relative to the folder from which the program is launched. User accounts are currently kept in memory and reset when the application restarts; this is a learning-project limitation to improve in a future version.

## OOP concepts demonstrated
- **Encapsulation:** private fields and controlled methods in model classes.
- **Inheritance:** `User`, `Admin` and `Technician` extend abstract `Person`.
- **Polymorphism:** overridden `showDashboard()` and `getRole()` methods.
- **Abstraction:** abstract `Person` class and `ComplaintRepository` interface.

## Architecture
`Main (console UI) → ComplaintService (business rules) → ComplaintRepository (data access) → FileComplaintRepository (file storage)`

This is an educational starter project. Demo passwords are plain text and should not be used for a production application.
