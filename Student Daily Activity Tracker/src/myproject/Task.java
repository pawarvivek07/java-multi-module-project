package myproject;

public class Task {
    private String date;
    private String task;

    public Task(String date, String task) {
        this.date = date;
        this.task = task;
    }

    public String toString() {
        return date + " : " + task;
    }
}

