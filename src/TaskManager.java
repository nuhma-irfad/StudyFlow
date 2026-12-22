import java.util.ArrayList;
import java.io.*;

public class TaskManager {
    private ArrayList<StudyTask> tasks = new ArrayList<>();
    private final String FILE_NAME = "tasks.dat";

    public TaskManager() {
        loadTasks();
    }

    public void addTask(String name, String subject,
                    String deadline, String priority) {
    tasks.add(new StudyTask(name, subject, deadline, priority));
    saveTasks();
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
            saveTasks();
            System.out.println("Task completed!");
        } else {
            System.out.println("Invalid task number.");
        }
    }

    public void deleteTask(int index) {
        if (index >= 1 && index <= tasks.size()) {
            tasks.remove(index - 1);
            saveTasks();
            System.out.println("Task deleted!");
        } else {
            System.out.println("Invalid task number.");
        }
    }

    private void saveTasks() {
        try (ObjectOutputStream output =
                 new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            output.writeObject(tasks);
        } catch (IOException e) {
            System.out.println("Error saving tasks.");
        }
    }

    @SuppressWarnings("unchecked")
    private void loadTasks() {
        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return;
        }

        try (ObjectInputStream input =
                 new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            tasks = (ArrayList<StudyTask>) input.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading saved tasks.");
        }
    }
    public void displayPendingTasks() {
    System.out.println("\n--- PENDING TASKS ---");

    for (StudyTask task : tasks) {
        if (!task.isCompleted()) {
            task.displayTask();
        }
    }
}

public void displayCompletedTasks() {
    System.out.println("\n--- COMPLETED TASKS ---");

    for (StudyTask task : tasks) {
        if (task.isCompleted()) {
            task.displayTask();
        }
    }
}

public void sortByPriority() {
    tasks.sort((task1, task2) ->
        getPriorityValue(task1.getPriority())
        - getPriorityValue(task2.getPriority())
    );

    System.out.println("\nTasks sorted by priority!");
    displayTasks();
}

private int getPriorityValue(String priority) {
    switch (priority.toLowerCase()) {
        case "high": return 1;
        case "medium": return 2;
        case "low": return 3;
        default: return 4;
    }
}
public ArrayList<StudyTask> getTasks() {
    return tasks;
}
}