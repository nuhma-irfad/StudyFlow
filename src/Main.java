
public class Main {

    public static void main(String[] args) {

        StudyTask task1 = new StudyTask(
            "Learn Java OOP",
            "Programming"
        );

        StudyTask task2 = new StudyTask(
            "Revise Calculus",
            "Mathematics"
        );

        task1.markCompleted();

        System.out.println("===== STUDYFLOW =====");

        task1.displayTask();

        System.out.println();

        task2.displayTask();
    }
}
