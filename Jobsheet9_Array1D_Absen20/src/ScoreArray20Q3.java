import java.util.Scanner;

public class ScoreArray20Q3 {
    public static void main(String[] args) {
        int[] finalScores = new int[10];
        Scanner input = new Scanner(System.in);

        // Bagian pengisian TETAP memakai for biasa, karena foreach tidak bisa mengisi elemen
        for (int i = 0; i < finalScores.length; i++) {
            System.out.print("Enter the score for student #" + (i + 1) + ": ");
            finalScores[i] = input.nextInt();
        }

        // Bagian menampilkan BISA diubah ke foreach, nomor mahasiswa dihitung dengan variabel terpisah
        int number = 1;
        for (int score : finalScores) {
            String status = (score > 70) ? "PASS" : "FAIL";
            System.out.println("Student #" + number + ": " + score + " (" + status + ")");
            number++;
        }
    }
}
