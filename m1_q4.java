//Write a program to print the multiplication table of a given number using a for loop

import java.util.Scanner;
public class m1_q4 {
    public static void main(String[] args){
        Scanner bow= new Scanner(System.in);
        System.out.println("enter a number:");
        int n= bow.nextInt();
        bow.close();
        System.out.println("the multiplication table of" + n + "is");
        int i=0;
        for(i=0; i<=10; i++){
            int p= n*i;
            System.out.println(n + "*" + i + "=" + p);
        }
    }
}
