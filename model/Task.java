package model;

import java.time.LocalDate;

public class Task {
    private String title;
    private LocalDate deadline;
    private boolean done;

    public Task(String title, LocalDate deadline) {
        this.title = title;
        this.deadline = deadline;
        this.done = false;
    }

    public void markDone() {
        this.done = true;
    }

    public boolean isDone() {
        return done;
    }

    public LocalDate getDeadline() {
        return deadline;
    }

    public String getTitle() {
        return title;
    }

    @Override
    public String toString() {
        return (done ? "✓ " : "○ ") + title + " | " + deadline;
    }
}
