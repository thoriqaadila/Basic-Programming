// Questions 1 and 2: parameterless function with a return value,
// and calling Menu() three times.
public class CafeQuestionsAttendanceNo {
    public static void Menu() {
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

    // A function WITHOUT parameters that RETURNS a value
    public static int menuCount() {
        return 6;
    }

    public static void main(String[] args) {
        Menu();
        Menu();
        Menu();
        System.out.println("Number of menu items: " + menuCount());
    }
}
