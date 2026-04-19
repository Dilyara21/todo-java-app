package storage;

import model.Task;
import service.TaskService;

import java.io.*;
import java.time.LocalDate;

public class FileStorage {
    private static final String FILE = "tasks.txt";

    public void save(java.util.List<Task> tasks) throws IOException {
        BufferedWriter writer = new BufferedWriter(new FileWriter(FILE));

        for (Task t : tasks) {
            writer.write(t.getTitle() + ";" + t.getDeadline() + ";" + t.isDone());
            writer.newLine();
        }

        writer.close();
    }

    public void load(TaskService service) throws IOException {
        File file = new File(FILE);
        if (!file.exists()) return;

        BufferedReader reader = new BufferedReader(new FileReader(file));
        String line;

        while ((line = reader.readLine()) != null) {
            String[] parts = line.split(";");

            Task task = new Task(
                parts[0],
                LocalDate.parse(parts[1])
            );

            if (Boolean.parseBoolean(parts[2])) {
                task.markDone();
            }

            service.add(task);
        }

        reader.close();
    }
}
