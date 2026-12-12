import java.util.Scanner;

public class AverageScoreArray20Q1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[] studentScores = new int[10];
        int total = 0;
        int passCount = 0;

        for (int i = 0; i < studentScores.length; i++) {
            System.out.print("Enter the score for student #" + (i + 1) + ": ");
            studentScores[i] = input.nextInt();
            total += studentScores[i];
            if (studentScores[i] > 70) {
                passCount++;
            }
        }

        double average = (double) total / studentScores.length;
        System.out.println("Total score: " + total);
        System.out.println("Average: " + average);
        System.out.println("Students passed (> 70): " + passCount);
    }
}
