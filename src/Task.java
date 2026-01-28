public class Task {

    private int id;
    private String title;
    private boolean completed;
    private String priority;

    public Task(int id, String title, String priority) {
        this.id = id;
        this.title = title;
        this.priority = priority;
        this.completed = false;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getPriority() {
        return priority;
    }

    public boolean isCompleted() {
        return completed;
    }

    // Setters
    public void setTitle(String title) {
        this.title = title;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    // Methods
    public void markAsCompleted() {
        this.completed = true;
    }

    public String getStatus() {
        return completed ? "Done" : "Pending";
    }
}

