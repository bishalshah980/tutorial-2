import java.util.Scanner;

public class GradeCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter marks: ");
        double marks = sc.nextDouble();

        String grade = (marks >= 90) ? "A+" :
                (marks >= 80) ? "A"  :
                (marks >= 76) ? "B+" :
                (marks >= 72) ? "B"  :
                (marks >= 68) ? "B-" :
                (marks >= 65) ? "C+" :
                (marks >= 60) ? "C"  :
                (marks >= 56) ? "C-" :
                (marks >= 50) ? "D+" :
                (marks >= 40) ? "D"  :
                "F";

        System.out.println("Grade: " + grade);

        sc.close();
    }
}