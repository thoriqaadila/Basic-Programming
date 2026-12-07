import java.util.Arrays;

public class NumberArray20Q1Fix {
    public static void main(String[] args) {
        // Tipe array diganti menjadi double agar bisa menampung 5.0 dan 7.5
        double[] numbers = new double[4];

        numbers[0] = 5.0;
        numbers[1] = 12867;
        numbers[2] = 7.5;
        numbers[3] = 2000000;

        for (int i = 0; i < numbers.length; i++) {
            System.out.println("numbers[" + i + "] = " + numbers[i]);
        }
        System.out.println(Arrays.toString(numbers));
    }
}
