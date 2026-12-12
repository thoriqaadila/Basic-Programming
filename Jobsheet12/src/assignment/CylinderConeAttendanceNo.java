import java.util.Locale;
import java.util.Scanner;

// Assignment 1 (odd attendance numbers)
public class CylinderConeAttendanceNo {
    static double circleArea(double r) {
        return Math.PI * r * r;
    }

    static double cylinderVolume(double r, double h) {
        return circleArea(r) * h;
    }

    static double cylinderSurfaceArea(double r, double h) {
        return 2 * circleArea(r) + 2 * Math.PI * r * h;
    }

    static double coneVolume(double r, double h) {
        return cylinderVolume(r, h) / 3;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US); // so decimals are typed with a dot (3.5)
        int choice;

        do {
            System.out.println("\n===== SOLID GEOMETRY MENU =====");
            System.out.println("1. Circle area");
            System.out.println("2. Cylinder volume");
            System.out.println("3. Cylinder surface area");
            System.out.println("4. Cone volume");
            System.out.println("0. Exit");
            System.out.print("Choose: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1: {
                    System.out.print("Enter radius: ");
                    double r = sc.nextDouble();
                    System.out.printf("Circle area = %.2f%n", circleArea(r));
                    break;
                }
                case 2: {
                    System.out.print("Enter radius: ");
                    double r = sc.nextDouble();
                    System.out.print("Enter height: ");
                    double h = sc.nextDouble();
                    System.out.printf("Cylinder volume = %.2f%n", cylinderVolume(r, h));
                    break;
                }
                case 3: {
                    System.out.print("Enter radius: ");
                    double r = sc.nextDouble();
                    System.out.print("Enter height: ");
                    double h = sc.nextDouble();
                    System.out.printf("Cylinder surface area = %.2f%n", cylinderSurfaceArea(r, h));
                    break;
                }
                case 4: {
                    System.out.print("Enter radius: ");
                    double r = sc.nextDouble();
                    System.out.print("Enter height: ");
                    double h = sc.nextDouble();
                    System.out.printf("Cone volume = %.2f%n", coneVolume(r, h));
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
