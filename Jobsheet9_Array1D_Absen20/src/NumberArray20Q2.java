import java.util.Arrays;

public class NumberArray20Q2 {
    public static void main(String[] args) {
        // Deklarasi sekaligus inisialisasi (tanpa new int[4])
        int[] numbers = {5, 13, -7, 17};

        for (int i = 0; i < numbers.length; i++) {
            System.out.println("numbers[" + i + "] = " + numbers[i]);
        }

        for (int number : numbers) {
            System.out.println(number);
        }

        System.out.println(Arrays.toString(numbers));
    }
}
