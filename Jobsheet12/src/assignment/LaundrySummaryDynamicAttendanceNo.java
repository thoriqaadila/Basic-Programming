import java.util.Locale;
import java.util.Scanner;

// Assignment 3b: number of services and days are read from the user
public class LaundrySummaryDynamicAttendanceNo {

    static void inputData(Scanner sc, int[][] data, String[] services, String[] days) {
        for (int i = 0; i < services.length; i++) {
            for (int j = 0; j < days.length; j++) {
                System.out.print(services[i] + " - " + days[j] + " (kg): ");
                data[i][j] = Integer.parseInt(sc.nextLine().trim());
            }
        }
    }

    static void displayTable(int[][] data, String[] services, int[] prices, String[] days) {
        System.out.printf("%-14s %-10s", "Service", "Price/kg");
        for (String day : days) {
            System.out.printf("%7s", day);
        }
        System.out.println();

        for (int i = 0; i < services.length; i++) {
            System.out.printf(Locale.US, "%-14s Rp%,-8d", services[i], prices[i]);
            for (int j = 0; j < days.length; j++) {
                System.out.printf("%7d", data[i][j]);
            }
            System.out.println();
        }
    }

    static int totalPerService(int[][] data, int serviceIndex) {
        int total = 0;
        for (int j = 0; j < data[serviceIndex].length; j++) {
            total += data[serviceIndex][j];
        }
        return total;
    }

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

    static int totalPerDay(int[][] data, int dayIndex) {
        int total = 0;
        for (int i = 0; i < data.length; i++) {
            total += data[i][dayIndex];
        }
        return total;
    }

    static int busiestDay(int[][] data) {
        int busiest = 0;
        for (int j = 1; j < data[0].length; j++) {
            if (totalPerDay(data, j) > totalPerDay(data, busiest)) {
                busiest = j;
            }
        }
        return busiest;
    }

    static void displayIncome(int[][] data, String[] services, int[] prices) {
        int totalIncome = 0;
        for (int i = 0; i < services.length; i++) {
            int income = totalPerService(data, i) * prices[i];
            totalIncome += income;
            System.out.printf(Locale.US, "%-14s : Rp%,d%n", services[i], income);
        }
        System.out.printf(Locale.US, "%-14s : Rp%,d%n", "TOTAL", totalIncome);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Number of services: ");
        int numServices = Integer.parseInt(sc.nextLine().trim());
        System.out.print("Number of days: ");
        int numDays = Integer.parseInt(sc.nextLine().trim());

        String[] services = new String[numServices];
        int[] prices = new int[numServices];
        for (int i = 0; i < numServices; i++) {
            System.out.print("Name of service " + (i + 1) + ": ");
            services[i] = sc.nextLine().trim();
            System.out.print("Price per kg of " + services[i] + ": ");
            prices[i] = Integer.parseInt(sc.nextLine().trim());
        }

        String[] days = new String[numDays];
        for (int j = 0; j < numDays; j++) {
            days[j] = "Day " + (j + 1);
        }

        int[][] data = new int[numServices][numDays];

        System.out.println("\n===== INPUT LAUNDRY WEIGHT =====");
        inputData(sc, data, services, days);

        System.out.println("\n===== LAUNDRY SUMMARY (kg) =====");
        displayTable(data, services, prices, days);

        System.out.println();
        for (int i = 0; i < numServices; i++) {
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
