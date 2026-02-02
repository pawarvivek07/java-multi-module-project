package myproject;

public class Note {
    private String date;
    private String note;

    public Note(String date, String note) {
        this.date = date;
        this.note = note;
    }

    public String toString() {
        return date + " : " + note;
    }
}

