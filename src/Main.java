
public class Main {

    // Method 1
    public static void displayWelcome() {
        System.out.println("========================");
        System.out.println("     WELCOME TO STUDYFLOW");
        System.out.println("========================");
    }

    // Method 2
    public static void displayTasks() {
        System.out.println("1. Study Java");
        System.out.println("2. Revise Mathematics");
        System.out.println("3. Complete assignment");
    }

    // Main method
    public static void main(String[] args) {

        displayWelcome();

        System.out.println("\nYour Study Tasks:");

        displayTasks();

        System.out.println("\nKeep learning!");
    }
}
