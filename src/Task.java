public class Task {

    int id;
    String title;
    boolean isCompleted;

    public Task(int id, String title) {
        this.id = id;
        this.title = title;
        this.isCompleted = false;
    }

    public void markAsCompleted() {
        isCompleted = true;
    }

    public String getStatus() {
        if (isCompleted) {
            return "Completed";
        } else {
            return "Pending";
        }
    }
}

