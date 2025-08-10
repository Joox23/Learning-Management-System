package com.example;

import java.util.Scanner;

public class Main {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        Admin mainAdmin = new Admin("Ali", "123", "2004-01-18", "MainAdmin", 8);
        Database.admins.add(mainAdmin);
        Student s1 = new Student("Youssef", "ddd", "2003-01-23", "cairo");
        Database.students.add(s1);
        Instructor I1 = new Instructor("Dr.Waleed", "123", "ECE", "2000-01-12");
        Database.instructors.add(I1);

        boolean running = true;
        while (running) {
            System.out.println("===== LMS Main Menu =====");
            System.out.println("1. Login as Student");
            System.out.println("2. Login as Instructor");
            System.out.println("3. Login as Admin");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // consume leftover newline

            switch (choice) {
                case 1:
                    System.out.println("\n--- Student Login ---");
                    System.out.print("Username: ");
                    String studentUsername = scanner.nextLine();
                    System.out.print("Password: ");
                    String studentPassword = scanner.nextLine();
                    Student s = Database.stringToStudent(studentUsername);
                    if (s != null && Validation.checkLoginStudent(studentUsername, studentPassword, s)) {
                        System.out.println("Login successful! Welcome, " + studentUsername);
                        studentDashboard(s);
                    } else {
                        System.out.println("username or password is wrong ");
                    }
                    break;

                case 2:
                    System.out.println("\n--- Instructor Login ---");
                    System.out.print("Username: ");
                    String instructorUsername = scanner.nextLine();
                    System.out.print("Password: ");
                    String instructorPassword = scanner.nextLine();
                    Instructor I = Database.stringToInstructor(instructorUsername);
                    if (I != null && Validation.checkLoginInstructor(instructorUsername, instructorPassword, I)) {
                        System.out.println("Login successful! Welcome, " + instructorUsername);
                        instructorDashboard(Database.stringToInstructor(instructorUsername));
                    } else {
                        System.out.println("username or password is wrong ");
                    }
                    break;

                case 3:
                    System.out.println("\n--- Admin Login ---");
                    System.out.print("Username: ");
                    String adminUsername = scanner.nextLine();
                    System.out.print("Password: ");
                    String adminPassword = scanner.nextLine();

                    Admin A = Database.stringToAdmin(adminUsername);
                    if (A != null && Validation.checkLoginAdmin(adminUsername, adminPassword, A)) {
                        System.out.println("Login successful! Welcome, " + adminUsername);
                        adminDashboard(A);
                    } else {
                        System.out.println("Username or password is wrong");
                    }
                    break;

                case 4:
                    running = false;
                    System.out.println("Exiting LMS... Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    // ===== Student Dashboard =====
    public static void studentDashboard(Student std) {
        boolean studentLoggedIn = true;

        while (studentLoggedIn) {
            System.out.println("\n===== Student Dashboard =====");
            System.out.println("1. View Available Courses");
            System.out.println("2. Enroll in a Course");
            System.out.println("3. Submit Assignment");
            System.out.println("4. View Wallet Balance");
            System.out.println("5. Charge My Wallet");
            System.out.println("6. Logout");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    Admin.viewAllCourses();
                    break;
                case 2:
                    System.out.println("Enter Course Name");
                    String enteredCourse = scanner.nextLine();
                    Course C = Database.stringtoCourse(enteredCourse);
                    if (Wallet.checkBalance(std,C))
                    {std.enrollCourse(C);
                    System.out.println("enrolled successfully");}
                    else
                        System.out.println("balance not sufficient");
                    break;
                case 3:
                    // submitAssignment();
                    break;
                case 4:
                    std.viewWalletBalance();
                    break;
                case 5:
                    System.out.println("Enter amount to be charged");
                    double amount = scanner.nextDouble();
                    scanner.nextLine(); // consume leftover newline
                    std.chargeMyWallet(amount);
                    break;
                case 6:
                    studentLoggedIn = false;
                    System.out.println("Logging out of Student Dashboard...");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    // ===== Instructor Dashboard =====
    public static void instructorDashboard(Instructor inst) {
        boolean instructorLoggedIn = true;

        while (instructorLoggedIn) {
            System.out.println("\n===== Instructor Dashboard =====");
            System.out.println("1. View Courses I Teach");
            System.out.println("2. Create Assignment");
            System.out.println("3. View Students in My Courses");
            System.out.println("4. View Wallet Balance");
            System.out.println("5.View Available Courses");
            System.out.println("6. Logout");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // consume leftover newline

            switch (choice) {
                case 1:
                    inst.viewCoursesTeaching();
                    break;
                case 2:
                    System.out.print("Enter title: ");
                    String title = scanner.nextLine();

                    System.out.print("Enter description: ");
                    String description = scanner.nextLine();

                    System.out.print("Enter due date (e.g., 2025-08-09): ");
                    String dueDate = scanner.nextLine();

                    System.out.print("Enter maximum score: ");
                    double maxScore = scanner.nextDouble();
                    scanner.nextLine(); // consume leftover newline

                    inst.creatAssignment(title, description, dueDate, maxScore);
                    break;
                case 3:
                    System.out.println("Enter Course Name");
                    String enteredCourse = scanner.nextLine();
                    Course C = Database.stringtoCourse(enteredCourse);
                    inst.viewEnrolledStudents(C);
                    break;
                case 4:
                    inst.viewWalletBalance();
                    break;
                case 5:
                    inst.vieAvailableCourses();
                    break;
                case 6:
                    instructorLoggedIn = false;
                    System.out.println("Logging out of Instructor Dashboard...");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    // ===== Admin Dashboard =====
    public static void adminDashboard(Admin admin) {
        boolean adminLoggedIn = true;

        while (adminLoggedIn) {
            System.out.println("\n===== Admin Dashboard =====");
            System.out.println("1. View All Students");
            System.out.println("2. View All Instructors");
            System.out.println("3. View All Courses");
            System.out.println("4. Create Course");
            System.out.println("5. Add New Instructor");
            System.out.println("6. Add Teaching Course To Instructor");
            System.out.println("7. Add New Student");
            System.out.println("8. Logout");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // consume leftover newline

            switch (choice) {
                case 1:
                    admin.viewAllStudents();
                    break;
                case 2:
                    admin.viewAllInstructors();
                    break;
                case 3:
                    admin.viewAllCourses();
                    break;
                case 4:
                    System.out.print("Enter course name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter course code: ");
                    String code = scanner.nextLine();

                    System.out.print("Enter category: ");
                    String category = scanner.nextLine();

                    System.out.print("Enter price: ");
                    double price = scanner.nextDouble();
                    scanner.nextLine(); // consume leftover newline

                    System.out.print("Enter instructor name: ");
                    String I = scanner.nextLine();

                    admin.createCourse(name, code, category, price, I);
                    break;
                case 5:
                    System.out.print("Enter username: ");
                    String username = scanner.nextLine();

                    System.out.print("Enter password: ");
                    String password = scanner.nextLine();

                    System.out.print("Enter specialization: ");
                    String specialization = scanner.nextLine();

                    System.out.print("Enter date of birth (e.g., 2000-05-21): ");
                    String dateOfBirth = scanner.nextLine();

                    admin.addNewInstructor(username, password, specialization, dateOfBirth);
                    break;
                case 6:
                    System.out.print("Enter instructor name: ");
                    String inst = scanner.nextLine();

                    System.out.print("Enter course name: ");
                    String course = scanner.nextLine();
                    admin.addTeachingCourseToInstructor(inst, course);
                    break;
                case 7:
                    System.out.print("Enter username: ");
                    String uname = scanner.nextLine();

                    System.out.print("Enter password: ");
                    String pass = scanner.nextLine();

                    System.out.print("Enter date of birth (e.g., 2000-05-21): ");
                    String dateOBirth = scanner.nextLine();

                    System.out.print("Enter address: ");
                    String address = scanner.nextLine();

                    admin.addNewStudent(uname, pass, dateOBirth, address);
                    break;
                case 8:
                    adminLoggedIn = false;
                    System.out.println("Logging out of Admin Dashboard...");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}
