import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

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
            System.out.println("6. View Pending Tasks");
            System.out.println("7. View Completed Tasks");
            System.out.println("8. Sort by Priority");

            choice = readNumber(input, "Choose an option: ");

            switch (choice) {

                case 1:
                    System.out.print("Task name: ");
                    String name = input.nextLine();

                    System.out.print("Subject: ");
                    String subject = input.nextLine();

                    String deadline = readDeadline(input);
                    String priority = readPriority(input);

                    manager.addTask(name, subject, deadline, priority);
                    break;

                case 2:
                    manager.displayTasks();
                    break;

                case 3:
                    int completeNumber =
                        readNumber(input, "Enter task number: ");
                    manager.completeTask(completeNumber);
                    break;

                case 4:
                    int deleteNumber =
                        readNumber(input, "Enter task number: ");
                    manager.deleteTask(deleteNumber);
                    break;

                case 5:
                    System.out.println("Thank you for using StudyFlow!");
                    break;

                case 6:
                    manager.displayPendingTasks();
                    break;

                case 7:
                    manager.displayCompletedTasks();
                    break;

                case 8:
                    manager.sortByPriority();
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 5);

        input.close();
    }

    private static int readNumber(Scanner input, String message) {
        while (true) {
            System.out.print(message);
            try {
                return Integer.parseInt(input.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private static String readDeadline(Scanner input) {
        while (true) {
            System.out.print("Deadline (YYYY-MM-DD): ");
            String date = input.nextLine();

            try {
                LocalDate.parse(date);
                return date;
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date. Example: 2026-12-28");
            }
        }
    }

    private static String readPriority(Scanner input) {
        while (true) {
            System.out.print("Priority (High/Medium/Low): ");
            String priority = input.nextLine().trim();

            if (priority.equalsIgnoreCase("High")
                    || priority.equalsIgnoreCase("Medium")
                    || priority.equalsIgnoreCase("Low")) {
                return priority;
            }

            System.out.println("Enter High, Medium, or Low.");
        }
    }
}