import java.util.Scanner;

// Questions 3 and 4: many menu items, menu validation, promo code and member discount
public class CafeOrderAttendanceNo {
    public static void Menu(String customerName, boolean isMember) {
        System.out.println("Welcome, " + customerName + "!");

        if (isMember) {
            System.out.println("You are a member, enjoy 10% off every purchase!");
        }

        System.out.println("===== CAFE RESTAURANT MENU =====");
        System.out.println("1. Black Coffee - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Toast - Rp 10,000");
        System.out.println("6. Fried Noodles - Rp 18,000");
        System.out.println("================================");
        System.out.println("Please choose the menu you would like.");
    }

    public static int calculateTotalPriceAttendanceNo(int menuChoice, int itemCount) {
        int[] itemPrices = {15000, 20000, 22000, 12000, 10000, 18000};

        int totalPrice = itemPrices[menuChoice - 1] * itemCount;
        return totalPrice;
    }

    // Returns the discount amount (in rupiah).
    // Multiply FIRST, then divide, so the int result is not truncated to 0.
    public static int calculateDiscount(int total, String promoCode, boolean isMember) {
        int percent = 0;

        if (promoCode.equals("DISCOUNT50")) {
            percent = 50;
        } else if (promoCode.equals("DISCOUNT30")) {
            percent = 30;
        } else {
            System.out.println("Invalid promo code");
        }

        if (isMember) {
            percent += 10; // additional 10% for members
        }

        return total * percent / 100;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter customer name: ");
        String customerName = sc.nextLine();
        System.out.print("Are you a member? (y/n): ");
        boolean isMember = sc.next().equalsIgnoreCase("y");

        System.out.println();
        Menu(customerName, isMember);

        int grandTotal = 0;
        while (true) {
            System.out.print("\nEnter the menu number (0 to finish): ");
            int menuChoice = sc.nextInt();

            if (menuChoice == 0) {
                break;
            }
            if (menuChoice < 1 || menuChoice > 6) {
                System.out.println("Menu not available");
                continue;
            }

            System.out.print("Enter the number of items you want to order: ");
            int itemCount = sc.nextInt();

            int subtotal = calculateTotalPriceAttendanceNo(menuChoice, itemCount);
            System.out.println("Subtotal: Rp" + subtotal);
            grandTotal += subtotal;
        }

        System.out.print("Enter promo code: ");
        String promoCode = sc.next();

        int discount = calculateDiscount(grandTotal, promoCode, isMember);
        int toPay = grandTotal - discount;

        System.out.println("\n===== PAYMENT SUMMARY =====");
        System.out.println("Total price   : Rp" + grandTotal);
        System.out.println("Discount      : Rp" + discount);
        System.out.println("Total to pay  : Rp" + toPay);
        sc.close();
    }
}
