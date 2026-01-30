import java.util.*;
public class StudentGradeCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int total = 0;
        System.out.print("Enter number of subjects: ");
        int n = sc.nextInt();
        for (int i = 1; i <= n; i++) {
            System.out.print("Enter marks: ");
            total += sc.nextInt();
        }
        double avg = total / (double) n;
        if (avg >= 90)
            System.out.println("Grade: A");
        else if (avg >= 75)
            System.out.println("Grade: B");
        else if (avg >= 60)
            System.out.println("Grade: C");
        else if (avg >= 40)
            System.out.println("Grade: D");
        else
            System.out.println("Grade: F");

        System.out.println("Total: " + total);
        System.out.println("Average: " + avg);
        sc.close();
    }
}
