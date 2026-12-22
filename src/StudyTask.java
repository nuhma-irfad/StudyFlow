
public class StudyTask {

    private String taskName;
    private String subject;
    private boolean completed;

    public StudyTask(String taskName, String subject) {
        this.taskName = taskName;
        this.subject = subject;
        this.completed = false;
    }

    public String getTaskName() {
        return taskName;
    }

    public String getSubject() {
        return subject;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void markCompleted() {
        completed = true;
    }

    public void displayTask() {
        String status = completed ? "Completed" : "Pending";
        System.out.println(taskName + " | " + subject + " | " + status);
    }
}
