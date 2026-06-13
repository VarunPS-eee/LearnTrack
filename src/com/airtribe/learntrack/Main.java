package com.airtribe.learntrack;

import com.airtribe.learntrack.entity.*;
import com.airtribe.learntrack.service.*;
import com.airtribe.learntrack.exception.*;

import java.util.Scanner;
import java.util.List;

public class Main {
    private static final StudentService studentService = new StudentService();
    private static final CourseService courseService = new CourseService();
    private static final EnrollmentService enrollmentService = new EnrollmentService();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== Welcome to LearnTrack Console System ===");
        boolean exit = false;

        while (!exit) {
            try {
                printMainMenu();
                int choice = Integer.parseInt(scanner.nextLine());
                switch (choice) {
                    case 1 -> handleStudentMenu();
                    case 2 -> handleCourseMenu();
                    case 3 -> handleEnrollmentMenu();
                    case 4 -> {
                        exit = true;
                        System.out.println("Exiting application... Goodbye!");
                    }
                    default -> System.out.println("[ERROR] Invalid option. Choose between 1-4.");
                }
            } catch (NumberFormatException e) {
                System.out.println("[ERROR] Please input a valid selection number.");
            } catch (Exception e) {
                System.out.println("An unexpected error occurred: " + e.getMessage());
            }
        }
    }

    private static void printMainMenu() {
        System.out.println("\n--- Main Menu ---");
        System.out.println("1. Student Management");
        System.out.println("2. Course Management");
        System.out.println("3. Enrollment Management");
        System.out.println("4. Exit");
        System.out.print("Select choice: ");
    }

    private static void handleStudentMenu() {
        System.out.println("\n-- Student Options --");
        System.out.println("1. Add New Student");
        System.out.println("2. View All Students");
        System.out.println("3. Search Student by ID");
        System.out.println("4. Deactivate Student");
        System.out.print("Select choice: ");

        try {
            int opt = Integer.parseInt(scanner.nextLine());
            switch (opt) {
                case 1 -> {
                    System.out.print("First Name: "); String fName = scanner.nextLine();
                    System.out.print("Last Name: "); String lName = scanner.nextLine();
                    System.out.print("Email (Press Enter to skip): "); String email = scanner.nextLine();
                    System.out.print("Batch Code: "); String batch = scanner.nextLine();

                    Student s = email.isBlank() ? studentService.addStudent(fName, lName, batch) : studentService.addStudent(fName, lName, email, batch);
                    System.out.println("[SUCCESS] Student added successfully! Assigned ID: " + s.getId());
                }
                case 2 -> {
                    List<Student> students = studentService.getAllStudents();
                    if (students.isEmpty()) System.out.println("No records found.");
                    else students.forEach(s -> System.out.println(s.getId() + " | " + s.getDisplayName()));
                }
                case 3 -> {
                    System.out.print("Enter Student ID: "); String id = scanner.nextLine();
                    Student s = studentService.findStudentById(id);
                    System.out.println("Found: " + s.getDisplayName() + " [Email: " + s.getEmail() + "]");
                }
                case 4 -> {
                    System.out.print("Enter Student ID to deactivate: "); String id = scanner.nextLine();
                    studentService.deactivateStudent(id);
                    System.out.println("[SUCCESS] Student status marked as inactive.");
                }
                default -> System.out.println("[ERROR] Choice out of range.");
            }
        } catch (EntityNotFoundException | NumberFormatException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }
    }

    private static void handleCourseMenu() {
        System.out.println("\n-- Course Options --");
        System.out.println("1. Add New Course");
        System.out.println("2. View All Courses");
        System.out.println("3. Change Course Activation Status");
        System.out.print("Select choice: ");

        try {
            int opt = Integer.parseInt(scanner.nextLine());
            switch (opt) {
                case 1 -> {
                    System.out.print("Course Title: "); String title = scanner.nextLine();
                    System.out.print("Description: "); String desc = scanner.nextLine();
                    System.out.print("Duration (in weeks): "); int weeks = Integer.parseInt(scanner.nextLine());
                    Course c = courseService.addCourse(title, desc, weeks);
                    System.out.println("[SUCCESS] Course created successfully! Assigned ID: " + c.getId());
                }
                case 2 -> {
                    List<Course> courses = courseService.getAllCourses();
                    if (courses.isEmpty()) System.out.println("No courses registered.");
                    else courses.forEach(c -> System.out.println(c.getDetails()));
                }
                case 3 -> {
                    System.out.print("Enter Course ID: "); String id = scanner.nextLine();
                    System.out.print("Activate? (true/false): "); boolean status = Boolean.parseBoolean(scanner.nextLine());
                    courseService.toggleCourseStatus(id, status);
                    System.out.println("[SUCCESS] Course activation state updated.");
                }
                default -> System.out.println("[ERROR] Choice out of range.");
            }
        } catch (EntityNotFoundException | NumberFormatException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }
    }

    private static void handleEnrollmentMenu() {
        System.out.println("\n-- Enrollment Options --");
        System.out.println("1. Register Student for Course");
        System.out.println("2. View Academic Track for Student");
        System.out.println("3. Update Registration Track Status");
        System.out.print("Select choice: ");

        try {
            int opt = Integer.parseInt(scanner.nextLine());
            switch (opt) {
                case 1 -> {
                    System.out.print("Student ID: "); String sId = scanner.nextLine();
                    studentService.findStudentById(sId); // validation
                    System.out.print("Course ID: "); String cId = scanner.nextLine();
                    Course c = courseService.findCourseById(cId); // validation
                    if (!c.isActive()) { System.out.println("[ERROR] Enrollment failed. Course is deactivated."); return; }

                    System.out.print("Date (YYYY-MM-DD): "); String date = scanner.nextLine();
                    Enrollment e = enrollmentService.enrollStudent(sId, cId, date);
                    System.out.println("[SUCCESS] Enrollment recorded successfully. Tracking ID: " + e.getId());
                }
                case 2 -> {
                    System.out.print("Student ID: "); String sId = scanner.nextLine();
                    List<Enrollment> track = enrollmentService.getEnrollmentsForStudent(sId);
                    if (track.isEmpty()) System.out.println("No enrollment maps found for this identifier.");
                    else track.forEach(e -> System.out.println("Map: " + e.getId() + " | Course ID: " + e.getCourseId() + " | Status: " + e.getStatus()));
                }
                case 3 -> {
                    System.out.print("Student ID: "); String sId = scanner.nextLine();
                    System.out.print("Course ID: "); String cId = scanner.nextLine();
                    System.out.print("Status Upgrade (COMPLETED/CANCELLED): "); String state = scanner.nextLine();
                    enrollmentService.updateStatus(sId, cId, state);
                    System.out.println("[SUCCESS] Log status updated.");
                }
                default -> System.out.println("[ERROR] Choice out of range.");
            }
        } catch (EntityNotFoundException | NumberFormatException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }
    }
}