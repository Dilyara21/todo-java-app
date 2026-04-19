import model.Task;
import service.TaskService;
import storage.FileStorage;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        TaskService service = new TaskService();
        FileStorage storage = new FileStorage();
        Scanner sc = new Scanner(System.in);

        storage.load(service);

        while (true) {
            System.out.println("\n1.Add 2.Show 3.Done 4.Delete 5.Sort 6.Save 7.Filter 0.Exit");
            int c = sc.nextInt();
            sc.nextLine();

            if (c == 1) {
                System.out.print("Title: ");
                String title = sc.nextLine();

                System.out.print("Deadline (YYYY-MM-DD): ");
                LocalDate date = LocalDate.parse(sc.nextLine());

                service.add(new Task(title, date));
            }

            else if (c == 2) {
                service.getAll().forEach(System.out::println);
            }

            else if (c == 3) {
                System.out.print("Index: ");
                service.markDone(sc.nextInt());
            }

            else if (c == 4) {
                System.out.print("Index: ");
                service.delete(sc.nextInt());
            }

            else if (c == 5) {
                service.sortByDeadline();
            }

            else if (c == 6) {
                storage.save(service.getAll());
                System.out.println("Saved!");
            }

            else if (c == 7) {
                System.out.println("1.Active 2.Done");
                int f = sc.nextInt();

                if (f == 1) service.getActiveTasks().forEach(System.out::println);
                else service.getDoneTasks().forEach(System.out::println);
            }

            else if (c == 0) break;
        }
    }
}
