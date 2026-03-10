public class m4_q3 {
    public static void main(String[] args) {
        String s1 = "Hello";
        s1.concat(" Aloo");
        System.out.println("String: " + s1);

        StringBuilder s2 = new StringBuilder("Hello");
        s2.append(" Java!");
        System.out.println("StringBuilder: " + s2);

        StringBuffer s3 = new StringBuffer("Hiyuuu");
        s3.append(" Catto");
        System.out.println("StringBuffer: " + s3);
    }
}
