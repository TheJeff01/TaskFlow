package taskflow.model;

import java.time.LocalDate;

public class Task {

    private String title;
    private String description;
    private LocalDate dueDate;
    private boolean completed;

    public Task(String title, String description, LocalDate dueDate) {
        this.title = title;
        this.description = description;
        this.dueDate = dueDate;
        this.completed = false;
    }

    public String getTitle() {
        return title;
    }

    public void markCompleted() {
        this.completed = true;
    }

    public boolean isCompleted() {
        return completed;
    }

    @Override
    public String toString() {
        return title + " | Due: " + dueDate + " | Completed: " + completed;
    }
    public String toFileString() {
    return title + ";" + description + ";" + dueDate + ";" + completed;
}

public static Task fromFileString(String line) {
    String[] parts = line.split(";");

    Task task = new Task(
            parts[0],
            parts[1],
            LocalDate.parse(parts[2])
    );
    if (Boolean.parseBoolean(parts[3])) {
        task.markCompleted();
    }
    return task;
}

}
