public class m5_q4 {
    static void check(int age) {
        if (age < 18) {
            throw new ArithmeticException("Age less than 18");
        } else {
            System.out.println("better luck next time");
        }
    }

    public static void main(String[] args) {
        try {
            check(15);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
