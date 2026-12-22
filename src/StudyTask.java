import java.io.Serializable;

public class StudyTask implements Serializable {
    private static final long serialVersionUID = 1L;

    private String taskName;
    private String subject;
    private String deadline;
    private String priority;
    private boolean completed;

    public StudyTask(String taskName, String subject,
                     String deadline, String priority) {
        this.taskName = taskName;
        this.subject = subject;
        this.deadline = deadline;
        this.priority = priority;
        this.completed = false;
    }

    public String getTaskName() {
        return taskName;
    }

    public String getSubject() {
        return subject;
    }

    public String getDeadline() {
        return deadline;
    }

    public String getPriority() {
        return priority;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void markCompleted() {
        completed = true;
    }

    public void displayTask() {
    String status = completed ? "Completed" : "Pending";

    if (!completed) {
        java.time.LocalDate dueDate =
            java.time.LocalDate.parse(deadline);

        if (dueDate.isBefore(java.time.LocalDate.now())) {
            status = "OVERDUE";
        }
    }

    System.out.println(
        taskName + " | " + subject +
        " | Due: " + deadline +
        " | Priority: " + priority +
        " | " + status
    );
}
}