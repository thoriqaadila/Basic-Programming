import java.util.Arrays;

public class NumberArray20 {
    public static void main(String[] args) {
        int[] numbers = new int[4];

        numbers[0] = 5;
        numbers[1] = 13;
        numbers[2] = -7;
        numbers[3] = 17;

        // for loop
        for (int i = 0; i < numbers.length; i++) {
            System.out.println("numbers[" + i + "] = " + numbers[i]);
        }

        // foreach loop
        for (int number : numbers) {
            System.out.println(number);
        }

        // Arrays.toString()
        System.out.println(Arrays.toString(numbers));
    }
}
