import java.util.Scanner;

// Assignment 1 (even attendance numbers)
public class CubePyramidAttendanceNo {
    static int squareArea(int s) {
        return s * s;
    }

    static int cubeVolume(int s) {
        return s * s * s;
    }

    static int cubeSurfaceArea(int s) {
        return 6 * squareArea(s);
    }

    // 3.0 (not 3) so the division is NOT truncated
    static double squarePyramidVolume(int s, int h) {
        return squareArea(s) * h / 3.0;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== SOLID GEOMETRY MENU =====");
            System.out.println("1. Square area");
            System.out.println("2. Cube volume");
            System.out.println("3. Cube surface area");
            System.out.println("4. Square pyramid volume");
            System.out.println("0. Exit");
            System.out.print("Choose: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1: {
                    System.out.print("Enter side: ");
                    int s = sc.nextInt();
                    System.out.println("Square area = " + squareArea(s));
                    break;
                }
                case 2: {
                    System.out.print("Enter side: ");
                    int s = sc.nextInt();
                    System.out.println("Cube volume = " + cubeVolume(s));
                    break;
                }
                case 3: {
                    System.out.print("Enter side: ");
                    int s = sc.nextInt();
                    System.out.println("Cube surface area = " + cubeSurfaceArea(s));
                    break;
                }
                case 4: {
                    System.out.print("Enter base side: ");
                    int s = sc.nextInt();
                    System.out.print("Enter height: ");
                    int h = sc.nextInt();
                    System.out.printf("Square pyramid volume = %.2f%n", squarePyramidVolume(s, h));
                    break;
                }
                case 0:
                    System.out.println("Thank you, program finished.");
                    break;
                default:
                    System.out.println("Invalid choice, please try again.");
            }
        } while (choice != 0);

        sc.close();
    }
}
