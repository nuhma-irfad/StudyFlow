

public class Main {

    public static void main(String[] args) {

        System.out.println("===== STUDYFLOW WEEKLY PLAN =====");

        String[] days = {
            "Monday",
            "Tuesday",
            "Wednesday",
            "Thursday",
            "Friday",
            "Saturday",
            "Sunday"
        };

        for (int i = 0; i < days.length; i++) {
            System.out.println((i + 1) + ". " + days[i]);
        }

        System.out.println("\nHave a productive week!");
    }
}
