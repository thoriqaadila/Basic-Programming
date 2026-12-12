import java.util.Locale;
import java.util.Scanner;

public class CampusCafe20 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Locale id = Locale.forLanguageTag("id-ID");

        String[] menu = {"Fried Rice", "Fried Noodles", "Toast", "French Fries", "Pulled Tea", "Cappuccino", "Chocolate Ice"};
        int[] prices = {15000, 13000, 10000, 12000, 8000, 18000, 20000};

        // ===== Daftar menu =====
        System.out.println("===== CAMPUS CAFE MENU =====");
        for (int i = 0; i < menu.length; i++) {
            System.out.println((i + 1) + ". " + String.format("%-14s", menu[i]) + String.format(id, "Rp %,7d", prices[i]));
        }
        System.out.println();

        // ===== Fitur pencarian menu (linear search) =====
        while (true) {
            System.out.print("Search menu (type 'done' to continue): ");
            String keyword = input.nextLine().trim();
            if (keyword.equalsIgnoreCase("done")) {
                break;
            }

            int foundIndex = -1;
            for (int i = 0; i < menu.length; i++) {
                if (menu[i].equalsIgnoreCase(keyword)) {
                    foundIndex = i;
                    break;
                }
            }

            if (foundIndex != -1) {
                System.out.println(menu[foundIndex] + " is available, price: Rp " + String.format(id, "%,d", prices[foundIndex]));
            } else {
                System.out.println("Sorry, \"" + keyword + "\" is not available.");
            }
        }
        System.out.println();

        // ===== Fitur pemesanan =====
        System.out.print("Enter the number of items to order: ");
        int count = Integer.parseInt(input.nextLine().trim());

        String[] orders = new String[count];   // array pesanan (terpisah dari array menu)
        int[] orderPrices = new int[count];
        int total = 0;

        for (int n = 0; n < count; n++) {
            int foundIndex = -1;
            while (foundIndex == -1) {
                System.out.print("Order #" + (n + 1) + " - enter menu name: ");
                String name = input.nextLine().trim();

                for (int i = 0; i < menu.length; i++) {
                    if (menu[i].equalsIgnoreCase(name)) {
                        foundIndex = i;
                        break;
                    }
                }

                if (foundIndex == -1) {
                    System.out.println("Menu \"" + name + "\" is not on the list, please try again.");
                }
            }
            orders[n] = menu[foundIndex];
            orderPrices[n] = prices[foundIndex];
            total += prices[foundIndex];
        }

        // ===== Daftar pesanan dan total =====
        System.out.println();
        System.out.println("========== ORDER LIST ==========");
        System.out.println(String.format("%-4s%-16s%s", "No", "Menu", "Price"));
        System.out.println("--------------------------------");
        for (int i = 0; i < orders.length; i++) {
            System.out.println(String.format("%-4d%-16s%s", (i + 1), orders[i], String.format(id, "Rp %,7d", orderPrices[i])));
        }
        System.out.println("--------------------------------");
        System.out.println(String.format("%-20s%s", "TOTAL", String.format(id, "Rp %,7d", total)));
        System.out.println("================================");
    }
}
