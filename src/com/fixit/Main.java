package com.fixit;

import com.fixit.model.*;
import com.fixit.repository.*;
import com.fixit.service.ComplaintService;
import com.fixit.util.InputUtil;
import java.util.*;

public class Main {
    private static final Scanner SC = new Scanner(System.in);
    private static final List<Person> PEOPLE = new ArrayList<>();
    private static ComplaintService complaintService;
    private static int nextUserId = 1;

    public static void main(String[] args) {
        complaintService = new ComplaintService(new FileComplaintRepository("data/complaints.txt"));
        PEOPLE.add(new Admin("ADM01", "System Admin", "admin@fixit.com", "admin123"));
        PEOPLE.add(new Technician("TECH01", "Ravi Technician", "tech@fixit.com", "tech123"));
        System.out.println("====================================\n       WELCOME TO FIXIT SYSTEM\n====================================");
        while (true) {
            System.out.println("\n1. User registration\n2. Login\n3. Exit");
            int choice = InputUtil.readInt(SC, "Choose: ");
            switch (choice) {
                case 1 -> register();
                case 2 -> login();
                case 3 -> { System.out.println("Thank you for using FixIt."); return; }
                default -> System.out.println("Invalid choice.");
            }
        }
    }
    private static void register() {
        String name = InputUtil.readNonEmpty(SC, "Name: ");
        String email = InputUtil.readNonEmpty(SC, "Email: ");
        if (PEOPLE.stream().anyMatch(p -> p.getEmail().equalsIgnoreCase(email))) {
            System.out.println("An account with this email already exists."); return;
        }
        String password = InputUtil.readNonEmpty(SC, "Password: ");
        User user = new User("USR" + String.format("%03d", nextUserId++), name, email, password);
        PEOPLE.add(user);
        System.out.println("Registration successful. Your user ID is " + user.getId());
    }
    private static void login() {
        String email = InputUtil.readNonEmpty(SC, "Email: ");
        String password = InputUtil.readNonEmpty(SC, "Password: ");
        Person person = PEOPLE.stream().filter(p -> p.getEmail().equalsIgnoreCase(email) && p.passwordMatches(password)).findFirst().orElse(null);
        if (person == null) { System.out.println("Invalid email or password."); return; }
        System.out.println("Welcome, " + person.getName() + "!");
        if (person instanceof Admin admin) adminMenu(admin);
        else if (person instanceof Technician technician) technicianMenu(technician);
        else if (person instanceof User user) userMenu(user);
    }
    private static void userMenu(User user) {
        boolean active = true;
        while (active) {
            user.showDashboard();
            switch (InputUtil.readInt(SC, "Choose: ")) {
                case 1 -> submitComplaint(user);
                case 2 -> printComplaints(complaintService.getByUser(user.getId()));
                case 3 -> trackComplaint(user);
                case 4 -> active = false;
                default -> System.out.println("Invalid choice.");
            }
        }
    }
    private static void submitComplaint(User user) {
        System.out.println("\nCategories: 1.Electrical  2.Plumbing  3.Internet  4.Cleaning  5.Other");
        int categoryChoice = InputUtil.readInt(SC, "Category: ");
        String[] categories = {"Electrical", "Plumbing", "Internet", "Cleaning", "Other"};
        if (categoryChoice < 1 || categoryChoice > categories.length) { System.out.println("Invalid category."); return; }
        String description = InputUtil.readNonEmpty(SC, "Describe the problem: ");
        System.out.println("Priority: 1.Low  2.Medium  3.High");
        int priorityChoice = InputUtil.readInt(SC, "Priority: ");
        if (priorityChoice < 1 || priorityChoice > 3) { System.out.println("Invalid priority."); return; }
        Priority priority = Priority.values()[priorityChoice - 1];
        Complaint c = complaintService.submit(user.getId(), categories[categoryChoice - 1], description, priority);
        System.out.println("Complaint submitted. ID: " + c.getId() + " | Status: " + c.getStatus());
    }
    private static void trackComplaint(User user) {
        String id = InputUtil.readNonEmpty(SC, "Complaint ID: ");
        Optional<Complaint> result = complaintService.find(id);
        if (result.isEmpty() || !result.get().getUserId().equals(user.getId())) { System.out.println("Complaint not found for your account."); return; }
        printComplaint(result.get());
    }
    private static void adminMenu(Admin admin) {
        boolean active = true;
        while (active) {
            admin.showDashboard();
            switch (InputUtil.readInt(SC, "Choose: ")) {
                case 1 -> printComplaints(complaintService.getAll());
                case 2 -> assignTechnician();
                case 3 -> System.out.println("Total: " + complaintService.getAll().size() + " | Pending: " + complaintService.count(ComplaintStatus.PENDING) + " | Assigned: " + complaintService.count(ComplaintStatus.ASSIGNED) + " | In progress: " + complaintService.count(ComplaintStatus.IN_PROGRESS) + " | Resolved: " + complaintService.count(ComplaintStatus.RESOLVED));
                case 4 -> active = false;
                default -> System.out.println("Invalid choice.");
            }
        }
    }
    private static void assignTechnician() {
        String id = InputUtil.readNonEmpty(SC, "Complaint ID: ");
        System.out.println("Available technician: TECH01 (Ravi Technician)");
        try { complaintService.assign(id, "TECH01"); System.out.println("Technician assigned successfully."); }
        catch (RuntimeException e) { System.out.println(e.getMessage()); }
    }
    private static void technicianMenu(Technician technician) {
        boolean active = true;
        while (active) {
            technician.showDashboard();
            switch (InputUtil.readInt(SC, "Choose: ")) {
                case 1 -> printComplaints(complaintService.getByTechnician(technician.getId()));
                case 2 -> updateComplaint(technician);
                case 3 -> active = false;
                default -> System.out.println("Invalid choice.");
            }
        }
    }
    private static void updateComplaint(Technician technician) {
        String id = InputUtil.readNonEmpty(SC, "Complaint ID: ");
        Optional<Complaint> found = complaintService.find(id);
        if (found.isEmpty() || !found.get().getTechnicianId().equals(technician.getId())) { System.out.println("Assigned complaint not found."); return; }
        System.out.println("1. IN_PROGRESS\n2. RESOLVED");
        int choice = InputUtil.readInt(SC, "New status: ");
        if (choice != 1 && choice != 2) { System.out.println("Invalid status."); return; }
        String remarks = choice == 2 ? InputUtil.readNonEmpty(SC, "Resolution remarks: ") : "-";
        try {
            complaintService.updateStatus(id, choice == 1 ? ComplaintStatus.IN_PROGRESS : ComplaintStatus.RESOLVED, remarks);
            System.out.println("Complaint updated successfully.");
        } catch (RuntimeException e) { System.out.println(e.getMessage()); }
    }
    private static void printComplaints(List<Complaint> complaints) {
        if (complaints.isEmpty()) { System.out.println("No complaints found."); return; }
        complaints.forEach(Main::printComplaint);
    }
    private static void printComplaint(Complaint c) {
        System.out.println("------------------------------------");
        System.out.println("ID: " + c.getId() + " | User: " + c.getUserId());
        System.out.println("Category: " + c.getCategory() + " | Priority: " + c.getPriority());
        System.out.println("Description: " + c.getDescription());
        System.out.println("Status: " + c.getStatus() + " | Technician: " + c.getTechnicianId());
        System.out.println("Created: " + c.getCreatedAt() + " | Remarks: " + c.getResolutionRemarks());
    }
}
