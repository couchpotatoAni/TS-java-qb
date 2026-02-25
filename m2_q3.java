//Write a program to demonstrate method overloading by creating multiple methods with
//the same name but different parameters.

public class m2_q3 {
    public static int add(int a, int b) {
        return a + b;
    }

    // Method with three integers
    public static int add(int a, int b, int c) {
        return a + b + c;
    }

    // Method with two double values
    public static double add(double a, double b) {
        return a + b;
    }

    public static void main(String[] args) {

        // Calling overloaded methods
        System.out.println("Sum of 2 integers: " + add(20, 5));
        System.out.println("Sum of 3 integers: " + add(20, 3, 10));
        System.out.println("Sum of 2 doubles: " + add(7.55, 4.5));
    }
}
