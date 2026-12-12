// Questions 1-4 of Experiment 4
public class VarargsQuestionsAttendanceNo {
    // Q2a: the same function, now using a for-each loop
    static void listVisitors(String... visitorNames) {
        System.out.println("Visitor Name List:");
        for (String name : visitorNames) {
            System.out.println("- " + name);
        }
    }

    // Q3: a normal parameter BEFORE the varargs parameter
    static void listVisitors(int tableNumber, String... visitorNames) {
        System.out.println("Table " + tableNumber + " - Visitor Name List:");
        for (String name : visitorNames) {
            System.out.println("- " + name);
        }
    }

    // Q4: sum of all prices passed in
    static int calculateTotalPurchase(int... prices) {
        int total = 0;
        for (int price : prices) {
            total += price;
        }
        return total;
    }

    public static void main(String[] args) {
        // Q1: no arguments at all
        listVisitors();

        // Q2b: pass an array instead of separate arguments
        String[] guests = {"Ali", "Budi", "Citra"};
        listVisitors(guests);

        // Q3: table number + names
        listVisitors(5, "Doni", "Eti");

        // Q4: 1, 3 and 5 arguments
        System.out.println("Total (1 price)  : Rp" + calculateTotalPurchase(15000));
        System.out.println("Total (3 prices) : Rp" + calculateTotalPurchase(15000, 20000, 22000));
        System.out.println("Total (5 prices) : Rp" + calculateTotalPurchase(15000, 20000, 22000, 12000, 10000));
    }
}
