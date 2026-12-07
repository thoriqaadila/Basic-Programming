public class NumberArray20Q4 {
    public static void main(String[] args) {
        int[] numbers = {5, 13, -7, 17};

        // Kondisi diubah menjadi i <= 4 (seharusnya i < 4)
        for (int i = 0; i <= 4; i++) {
            System.out.println("numbers[" + i + "] = " + numbers[i]);
        }
    }
}
