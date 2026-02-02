package myproject;

import java.util.ArrayList;
import java.util.Scanner;

public class TrackerService {

    ArrayList<Task> tasks = new ArrayList<>();
    ArrayList<Attendance> attendanceList = new ArrayList<>();
    ArrayList<Note> notes = new ArrayList<>();

    Scanner sc = new Scanner(System.in);

    public void addTask() {
        System.out.print("Enter date (dd-mm): ");
        String date = sc.next();
        sc.nextLine();
        System.out.print("Enter task: ");
        String task = sc.nextLine();

        tasks.add(new Task(date, task));
        System.out.println("Task added successfully ✅");
    }

    public void markAttendance() {
        System.out.print("Enter date (dd-mm): ");
        String date = sc.next();
        attendanceList.add(new Attendance(date, "Present"));
        System.out.println("Attendance marked ✅");
    }

    public void addNote() {
        System.out.print("Enter date (dd-mm): ");
        String date = sc.next();
        sc.nextLine();
        System.out.print("Enter note: ");
        String note = sc.nextLine();

        notes.add(new Note(date, note));
        System.out.println("Note saved 📝");
    }

    public void viewSummary() {
        System.out.println("\n--- TASKS ---");
        for (Task t : tasks)
            System.out.println(t);

        System.out.println("\n--- ATTENDANCE ---");
        for (Attendance a : attendanceList)
            System.out.println(a);

        System.out.println("\n--- NOTES ---");
        for (Note n : notes)
            System.out.println(n);
    }
}

