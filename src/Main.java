// Main.java
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Task> tasks = new ArrayList<>();
        int taskIdCounter = 1;
        boolean running = true;

        while (running) {
            System.out.println("\n=== TaskCore ===");
            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Mark Task as Completed");
            System.out.println("4. Delete Task");
            System.out.println("5. Exit");

            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // clear buffer

            switch (choice) {
                case 1:
                    System.out.print("Enter task title: ");
                    String title = scanner.nextLine();
                    tasks.add(new Task(taskIdCounter++, title));
                    System.out.println("Task added successfully.");
                    break;

                case 2:
                    if (tasks.isEmpty()) {
                        System.out.println("No tasks available.");
                    } else {
                        for (Task task : tasks) {
                            System.out.println(task.id + ". " + task.title + " [" + task.getStatus() + "]");
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter task ID to mark as completed: ");
                    int completeId = scanner.nextInt();
                    scanner.nextLine(); // clear buffer
                    boolean found = false;
                    for (Task task : tasks) {
                        if (task.id == completeId) {
                            task.markAsCompleted();
                            System.out.println("Task marked as completed.");
                            found = true;
                            break;
                        }
                    }
                    if (!found) System.out.println("Task not found.");
                    break;

                case 4:
                    System.out.print("Enter task ID to delete: ");
                    int deleteId = scanner.nextInt();
                    scanner.nextLine(); // clear buffer
                    boolean removed = tasks.removeIf(task -> task.id == deleteId);
                    if (removed) {
                        System.out.println("Task deleted successfully.");
                    } else {
                        System.out.println("Task not found.");
                    }
                    break;

                case 5:
                    running = false;
                    System.out.println("Exiting TaskCore...");
                    break;

                default:
                    System.out.println("Invalid option. Please choose 1-5.");
            }
        }

        scanner.close();
    }
}



