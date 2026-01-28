import java.util.ArrayList;
import java.util.Scanner;
import java.io.*;

public class Main {

    static Scanner scanner = new Scanner(System.in);
    static ArrayList<Task> tasks = new ArrayList<>();
    static int taskIdCounter = 1;

    public static void main(String[] args) {

        loadTasks();
        updateTaskIdCounter();

        boolean running = true;

        while (running) {
            showMenu();
            int choice = getChoice();

            switch (choice) {
                case 1 -> addTask();
                case 2 -> viewTasks();
                case 3 -> completeTask();
                case 4 -> editTask();
                case 5 -> deleteTask();
                case 6 -> {
                    saveTasks();
                    System.out.println("Exiting TaskCore...");
                    running = false;
                }
                default -> System.out.println("Invalid option. Try again.");
            }
        }

        scanner.close();
    }

    // ===== MENU =====
    static void showMenu() {
        System.out.println("\n=== TASKCORE MENU ===");
        System.out.println("1. Add Task");
        System.out.println("2. View Tasks");
        System.out.println("3. Mark Task as Completed");
        System.out.println("4. Edit Task");
        System.out.println("5. Delete Task");
        System.out.println("6. Exit");
        System.out.print("Choose an option: ");
    }

    static int getChoice() {
        int choice = scanner.nextInt();
        scanner.nextLine();
        return choice;
    }

    // ===== ADD TASK =====
    static void addTask() {
        System.out.print("Enter task title: ");
        String title = scanner.nextLine();

        if (title.trim().isEmpty()) {
            System.out.println("Task title cannot be empty.");
            return;
        }

        for (Task task : tasks) {
            if (task.getTitle().equalsIgnoreCase(title)) {
                System.out.println("Task already exists.");
                return;
            }
        }

        System.out.print("Enter priority (Low / Medium / High): ");
        String priority = scanner.nextLine();

        Task task = new Task(taskIdCounter++, title, priority);
        tasks.add(task);
        saveTasks();

        System.out.println("Task added successfully.");
    }

    // ===== VIEW TASKS =====
    static void viewTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks available.");
            return;
        }

        System.out.println("\n--- TASK LIST ---");
        for (Task task : tasks) {
            System.out.println(
                    task.getId() + ". " +
                            task.getTitle() +
                            " | Priority: " + task.getPriority() +
                            " | Status: " + task.getStatus()
            );
        }
        System.out.println("-----------------\n");
    }

    // ===== COMPLETE TASK =====
    static void completeTask() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks to complete.");
            return;
        }

        System.out.print("Enter task ID to mark as completed: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        for (Task task : tasks) {
            if (task.getId() == id) {
                task.markAsCompleted();
                saveTasks();
                System.out.println("Task marked as completed.");
                return;
            }
        }

        System.out.println("Task not found.");
    }

    // ===== EDIT TASK =====
    static void editTask() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks to edit.");
            return;
        }

        System.out.print("Enter task ID to edit: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        for (Task task : tasks) {
            if (task.getId() == id) {

                System.out.print("Enter new title: ");
                String newTitle = scanner.nextLine();

                if (newTitle.trim().isEmpty()) {
                    System.out.println("Title cannot be empty.");
                    return;
                }

                System.out.print("Enter new priority (Low / Medium / High): ");
                String newPriority = scanner.nextLine();

                task.setTitle(newTitle);
                task.setPriority(newPriority);
                saveTasks();

                System.out.println("Task updated successfully.");
                return;
            }
        }

        System.out.println("Task not found.");
    }

    // ===== DELETE TASK =====
    static void deleteTask() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks to delete.");
            return;
        }

        System.out.print("Enter task ID to delete: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        for (int i = 0; i < tasks.size(); i++) {
            if (tasks.get(i).getId() == id) {
                tasks.remove(i);
                saveTasks();
                System.out.println("Task deleted successfully.");
                return;
            }
        }

        System.out.println("Task not found.");
    }

    // ===== FILE SAVE =====
    static void saveTasks() {
        try (FileWriter writer = new FileWriter("tasks.txt")) {
            for (Task task : tasks) {
                writer.write(
                        task.getId() + "," +
                                task.getTitle() + "," +
                                task.getPriority() + "," +
                                task.isCompleted() + "\n"
                );
            }
        } catch (IOException e) {
            System.out.println("Error saving tasks.");
        }
    }

    // ===== FILE LOAD =====
    static void loadTasks() {
        File file = new File("tasks.txt");
        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");

                int id = Integer.parseInt(parts[0]);
                String title = parts[1];
                String priority = parts[2];
                boolean completed = Boolean.parseBoolean(parts[3]);

                Task task = new Task(id, title, priority);
                if (completed) task.markAsCompleted();

                tasks.add(task);
            }
        } catch (Exception e) {
            System.out.println("Error loading tasks.");
        }
    }

    static void updateTaskIdCounter() {
        for (Task task : tasks) {
            if (task.getId() >= taskIdCounter) {
                taskIdCounter = task.getId() + 1;
            }
        }
    }
}



