// Question 5: a parameter is a separate (local) variable
public class ChangeNameAttendanceNo {
    public static void changeName(String name) {
        name = "Guest";
        System.out.println("Inside the function: " + name);
    }

    public static void main(String[] args) {
        String name = "Andi";
        changeName(name);
        System.out.println("In main: " + name);
    }
}
