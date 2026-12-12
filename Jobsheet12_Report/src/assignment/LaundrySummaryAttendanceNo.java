import java.util.Locale;
import java.util.Scanner;

// Assignment 3a: laundry summary (4 services x 6 days)
public class LaundrySummaryAttendanceNo {

    // Input the laundry weight of every service for every day
    static void inputData(Scanner sc, int[][] data, String[] services, String[] days) {
        for (int i = 0; i < services.length; i++) {
            for (int j = 0; j < days.length; j++) {
                System.out.print(services[i] + " - " + days[j] + " (kg): ");
                data[i][j] = sc.nextInt();
            }
        }
    }

    // Display everything in table form
    static void displayTable(int[][] data, String[] services, int[] prices, String[] days) {
        System.out.printf("%-12s %-10s", "Service", "Price/kg");
        for (String day : days) {
            System.out.printf("%5s", day);
        }
        System.out.println();

        for (int i = 0; i < services.length; i++) {
            System.out.printf(Locale.US, "%-12s Rp%,-8d", services[i], prices[i]);
            for (int j = 0; j < days.length; j++) {
                System.out.printf("%5d", data[i][j]);
            }
            System.out.println();
        }
    }

    // Total weight of one service over all days
    static int totalPerService(int[][] data, int serviceIndex) {
        int total = 0;
        for (int j = 0; j < data[serviceIndex].length; j++) {
            total += data[serviceIndex][j];
        }
        return total;
    }

    // Service with the highest total weight
    static void displayTopService(int[][] data, String[] services) {
        int topIndex = 0;
        for (int i = 1; i < services.length; i++) {
            if (totalPerService(data, i) > totalPerService(data, topIndex)) {
                topIndex = i;
            }
        }
        System.out.println("Service with the highest total weight: " + services[topIndex]
                + " (" + totalPerService(data, topIndex) + " kg)");
    }

    // Total weight of all services on one day
    static int totalPerDay(int[][] data, int dayIndex) {
        int total = 0;
        for (int i = 0; i < data.length; i++) {
            total += data[i][dayIndex];
        }
        return total;
    }

    // Index of the busiest day
    static int busiestDay(int[][] data) {
        int busiest = 0;
        for (int j = 1; j < data[0].length; j++) {
            if (totalPerDay(data, j) > totalPerDay(data, busiest)) {
                busiest = j;
            }
        }
        return busiest;
    }

    // Income of each service and the total income
    static void displayIncome(int[][] data, String[] services, int[] prices) {
        int totalIncome = 0;
        for (int i = 0; i < services.length; i++) {
            int income = totalPerService(data, i) * prices[i];
            totalIncome += income;
            System.out.printf(Locale.US, "%-12s : Rp%,d%n", services[i], income);
        }
        System.out.printf(Locale.US, "%-12s : Rp%,d%n", "TOTAL", totalIncome);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] services = {"Wash & Dry", "Wash & Iron", "Iron Only", "Express"};
        int[] prices = {6000, 8000, 5000, 12000};
        String[] days = {"Mon", "Tue", "Wed", "Thu", "Fri", "Sat"};
        int[][] data = new int[services.length][days.length];

        System.out.println("===== INPUT LAUNDRY WEIGHT =====");
        inputData(sc, data, services, days);

        System.out.println("\n===== LAUNDRY SUMMARY (kg) =====");
        displayTable(data, services, prices, days);

        System.out.println();
        for (int i = 0; i < services.length; i++) {
            System.out.println("Total " + services[i] + ": " + totalPerService(data, i) + " kg");
        }

        System.out.println();
        displayTopService(data, services);

        int busiest = busiestDay(data);
        System.out.println("Busiest day: " + days[busiest] + " (" + totalPerDay(data, busiest) + " kg)");

        System.out.println("\n===== INCOME =====");
        displayIncome(data, services, prices);

        sc.close();
    }
}
