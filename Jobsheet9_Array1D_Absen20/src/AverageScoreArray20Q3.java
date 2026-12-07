public class AverageScoreArray20Q3 {
    public static void main(String[] args) {
        int[] studentScores = {85, 60, 72, 90, 45, 78, 66, 95, 50, 71};
        int total = 0;
        for (int score : studentScores) {
            total += score;
        }

        // Tanpa casting: int / int menghasilkan int (bagian desimal dibuang)
        double withoutCast = total / studentScores.length;
        // Dengan casting: total diubah ke double lebih dulu, hasilnya double
        double withCast = (double) total / studentScores.length;

        System.out.println("Without cast: " + withoutCast);
        System.out.println("With cast: " + withCast);
    }
}
