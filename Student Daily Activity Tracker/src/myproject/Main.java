package myproject;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Student student = new Student("tejasvi", "1234");
        TrackerService service = new TrackerService();

        System.out.print("Username: ");
        String u = sc.next();
        System.out.print("Password: ");
        String p = sc.next();

        if (!student.login(u, p)) {
            System.out.println("Invalid Login ❌");
            return;
        }

        System.out.println("Login Successful ✅");

        int choice;
        do {
            System.out.println("\n--- DASHBOARD ---");
            System.out.println("1. Add Daily Task");
            System.out.println("2. Mark Attendance");
            System.out.println("3. Add Notes");
            System.out.println("4. View Weekly Summary");
            System.out.println("5. Logout");
            System.out.print("Choose: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1 -> service.addTask();
                case 2 -> service.markAttendance();
                case 3 -> service.addNote();
                case 4 -> service.viewSummary();
                case 5 -> System.out.println("Logged out 🚪");
                default -> System.out.println("Invalid choice");
            }
        } while (choice != 5);
    }
}

