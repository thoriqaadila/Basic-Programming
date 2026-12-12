public class FunctionTrace {
    static int multiplyByTwo(int x) {
        return x * 2;
    }

    static int add(int a, int b) {
        return a + b;
    }

    static void display(int n) {
        for (int i = n; i > 0; i -= 2) {
            System.out.print(i + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int a = multiplyByTwo(3);
        int b = add(a, multiplyByTwo(1));
        display(b);
        display(add(b, -a) + 1);
    }
}
