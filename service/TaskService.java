package service;

import model.Task;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class TaskService {
    private List<Task> tasks = new ArrayList<>();

    public void add(Task task) {
        tasks.add(task);
    }

    public void delete(int index) {
        if (index >= 0 && index < tasks.size()) {
            tasks.remove(index);
        }
    }

    public void markDone(int index) {
        if (index >= 0 && index < tasks.size()) {
            tasks.get(index).markDone();
        }
    }

    public List<Task> getAll() {
        return tasks;
    }

    public void sortByDeadline() {
        tasks.sort(Comparator.comparing(Task::getDeadline));
    }

    public List<Task> getActiveTasks() {
        return tasks.stream().filter(t -> !t.isDone()).toList();
    }

    public List<Task> getDoneTasks() {
        return tasks.stream().filter(Task::isDone).toList();
    }
}
