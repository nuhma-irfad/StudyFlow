
import java.util.ArrayList;

public class TaskManager {

    private ArrayList<StudyTask> tasks = new ArrayList<>();

    public void addTask(String name, String subject) {
        tasks.add(new StudyTask(name, subject));
        System.out.println("Task added successfully!");
    }

    public void displayTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks available.");
            return;
        }

        for (int i = 0; i < tasks.size(); i++) {
            System.out.print((i + 1) + ". ");
            tasks.get(i).displayTask();
        }
    }

    public void completeTask(int index) {
        if (index >= 1 && index <= tasks.size()) {
            tasks.get(index - 1).markCompleted();
            System.out.println("Task completed!");
        } else {
            System.out.println("Invalid task number.");
        }
    }

    public void deleteTask(int index) {
        if (index >= 1 && index <= tasks.size()) {
            tasks.remove(index - 1);
            System.out.println("Task deleted!");
        } else {
            System.out.println("Invalid task number.");
        }
    }
}

