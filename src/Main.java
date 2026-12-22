
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        TaskManager manager = new TaskManager();

        int choice;

        do {
            System.out.println("\n===== STUDYFLOW =====");
            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Complete Task");
            System.out.println("4. Delete Task");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Task name: ");
                    String name = input.nextLine();

                    System.out.print("Subject: ");
                    String subject = input.nextLine();

                    manager.addTask(name, subject);
                    break;

                case 2:
                    manager.displayTasks();
                    break;

                case 3:
                    System.out.print("Enter task number: ");
                    manager.completeTask(input.nextInt());
                    break;

                case 4:
                    System.out.print("Enter task number: ");
                    manager.deleteTask(input.nextInt());
                    break;

                case 5:
                    System.out.println("Thank you for using StudyFlow!");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 5);

        input.close();
    }
}
