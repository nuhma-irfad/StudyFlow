
public class StudyTask {

    String taskName;
    String subject;
    boolean completed;

    // Constructor
    public StudyTask(String taskName, String subject) {
        this.taskName = taskName;
        this.subject = subject;
        this.completed = false;
    }

    public void displayTask() {
        System.out.println("Task: " + taskName);
        System.out.println("Subject: " + subject);
        System.out.println("Completed: " + completed);
    }
}
