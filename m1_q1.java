//. Write a program to check if a given number is positive, negative, or zero
import java.util.Scanner;
public class m1_q1 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int n = sc.nextInt();
        if (n>0){
            System.out.println("number is positive");
        }else if(n==0){
            System.out.println("number is zero");
        }else{
            System.out.println("number is negative");
        }
    }
}