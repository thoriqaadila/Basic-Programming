import java.util.Scanner;

public class ScoreSearch20Q3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] scores = {78, 65, 90, 55, 88, 72};

        System.out.print("Enter the score to search (key): ");
        int key = input.nextInt();
        boolean found = false;

        for (int i = 0; i < scores.length; i++) {
            if (scores[i] == key) {
                System.out.println("Score " + key + " was found at index " + i);
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("The value you are looking for was not found.");
            System.out.println("Score " + key + " does not exist in the array "
                    + java.util.Arrays.toString(scores) + " (" + scores.length + " elements checked).");
        }
    }
}
