
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("===== STUDYFLOW EXAM EVALUATOR =====");

        System.out.print("Enter your marks (0-100): ");
        int marks = input.nextInt();

        if (marks < 0 || marks > 100) {
            System.out.println("Invalid marks! Enter between 0 and 100.");
        }
        else if (marks >= 75) {
            System.out.println("Result: Distinction");
        }
        else if (marks >= 65) {
            System.out.println("Result: Very Good");
        }
        else if (marks >= 50) {
            System.out.println("Result: Pass");
        }
        else {
            System.out.println("Result: Needs Improvement");
        }

        input.close();
    }
}
