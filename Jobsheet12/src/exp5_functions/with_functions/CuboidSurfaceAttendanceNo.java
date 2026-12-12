// Question 3 and 4: argument order and surface area that re-uses calculateArea
public class CuboidSurfaceAttendanceNo {
    static int calculateArea(int length, int width) {
        return length * width;
    }

    static int calculateVolume(int height, int a, int b) {
        return calculateArea(a, b) * height;
    }

    static int calculateCuboidSurfaceArea(int length, int width, int height) {
        return 2 * (calculateArea(length, width)
                  + calculateArea(length, height)
                  + calculateArea(width, height));
    }

    // Q3: an example where swapping the arguments gives a WRONG result
    static int subtract(int a, int b) {
        return a - b;
    }

    public static void main(String[] args) {
        int length = 4, width = 3, height = 5;

        // Q3: correct order vs. swapped order
        System.out.println("calculateVolume(height, length, width) = " + calculateVolume(height, length, width));
        System.out.println("calculateVolume(length, width, height) = " + calculateVolume(length, width, height));
        System.out.println("subtract(10, 3) = " + subtract(10, 3));
        System.out.println("subtract(3, 10) = " + subtract(3, 10));
        System.out.println();

        // Q4: 3 cuboids of different sizes
        int[][] cuboids = {{4, 3, 5}, {2, 2, 2}, {6, 2, 3}};
        for (int i = 0; i < cuboids.length; i++) {
            int l = cuboids[i][0];
            int w = cuboids[i][1];
            int h = cuboids[i][2];
            System.out.println("Cuboid " + (i + 1) + " (" + l + " x " + w + " x " + h + ")");
            System.out.println("  Surface area: " + calculateCuboidSurfaceArea(l, w, h));
            System.out.println("  Volume      : " + calculateVolume(h, l, w));
        }
    }
}
