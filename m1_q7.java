//Write a program to print a pyramid pattern using nested loops for a given number of
//rows

import java.util.Scanner;
public class m1_q7 {
    public static void main(String[] args){
        Scanner meh= new Scanner(System.in);
        System.out.println("Enter no. of rows:");
        int rows= meh.nextInt();
        meh.close();
        for (int i=1; i<=rows; i++){
            for (int j=1;j<=rows-1;j++){
            }
            for (int k=1; k<= (2*i-1); k++){
                System.out.println("*");
            }
            System.out.println();
        }
    }
}
