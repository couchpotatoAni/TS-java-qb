//Write a program that takes a student's marks as input and prints the corresponding
//grade (A, B, C, D, or F) using a switch statement

import java.util.Scanner;
public class m1_q3 {
    public static void main(String[] args) {
        Scanner meow = new Scanner(System.in);
        System.out.println("enter the student's marks(0-100):");
        if(meow.hasNextInt()){
            int n = meow.nextInt();
            if (n >= 0 && n <= 100) {
                char grade = calculateGrade(n);
                System.out.println("the grade is:" + grade);
            } else {
                System.out.println("invalid i/p and it has to be b/w 0-100.");
            }
        }
        else{
        System.out.println("invalid i/p, valid i/p needed");
    }
    meow.close();
}
    public static char calculateGrade(int n) {
    char grade;
    if (n>=90){
        grade= 'A';
    } else if(n>=80){
        grade='B';
    } else if(n>=70){
        grade= 'C';
    } else if(n>=60){
        grade= 'D';
    } else{
        grade= 'F';
    }
    return grade;
    }
}
