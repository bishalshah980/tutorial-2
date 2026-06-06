import java.util.Scanner;

public class FitnessChallengeTracker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int totalSteps = 0;
        int highestSteps = 0;

        for (int i = 1; i <= 7; i++) {
            System.out.print("Enter steps for Day " + i + ": ");
            int steps = sc.nextInt();

            totalSteps += steps;

            if (steps > highestSteps) {
                highestSteps = steps;
            }
        }

        double averageSteps = (double) totalSteps / 7;

        System.out.println("\nTotal Steps: " + totalSteps);
        System.out.println("Average Steps: " + averageSteps);
        System.out.println("Highest Steps: " + highestSteps);

        sc.close();
    }
}