import java.util.Locale;
import java.util.Scanner;

// Assignment 2: Waste bank
public class WasteBankAttendanceNo {
    static final double PRICE_PER_KG = 3000;

    // a. read n deposits and return them as an array
    static double[] inputDeposits(Scanner sc, int n) {
        double[] deposits = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Deposit weight of customer " + (i + 1) + " (kg): ");
            deposits[i] = sc.nextDouble();
        }
        return deposits;
    }

    // b. display every deposit
    static void displayDeposits(double[] deposits) {
        for (int i = 0; i < deposits.length; i++) {
            System.out.printf("Customer %d : %.2f kg%n", (i + 1), deposits[i]);
        }
    }

    // c. total weight of all deposits
    static double totalDeposits(double[] deposits) {
        double total = 0;
        for (double weight : deposits) {
            total += weight;
        }
        return total;
    }

    // d. balance in rupiah
    static double calculateBalance(double weight, double pricePerKg) {
        return weight * pricePerKg;
    }

    // e. index of the customer with the largest deposit
    static int topDepositor(double[] deposits) {
        int topIndex = 0;
        for (int i = 1; i < deposits.length; i++) {
            if (deposits[i] > deposits[topIndex]) {
                topIndex = i;
            }
        }
        return topIndex;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US); // decimals are typed with a dot (12.5)

        System.out.print("Enter the number of customers (N): ");
        int n = sc.nextInt();

        double[] deposits = inputDeposits(sc, n);

        System.out.println("\n===== DEPOSIT DATA =====");
        displayDeposits(deposits);

        System.out.println("\n===== BALANCE OF EACH CUSTOMER (Rp3,000 per kg) =====");
        for (int i = 0; i < deposits.length; i++) {
            double balance = calculateBalance(deposits[i], PRICE_PER_KG);
            System.out.printf(Locale.US, "Customer %d : Rp%,.0f%n", (i + 1), balance);
        }

        System.out.printf("%nTotal deposits : %.2f kg%n", totalDeposits(deposits));

        int top = topDepositor(deposits);
        System.out.printf("Top depositor  : Customer %d (%.2f kg)%n", (top + 1), deposits[top]);

        sc.close();
    }
}
