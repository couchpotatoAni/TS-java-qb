//Write a program with a method that calculates the factorial of a number using
//recursion

public class m2_q1 {
    public static long calculateFactorial(int n){
        if (n==0 || n==1){
            return 1;
        }
        else{
            return n * calculateFactorial(n-1);
        }
    }
    public static void main(String[] args){
        int num=5;
        if(num<0){
            System.out.println("factorial of the number isnt defined.");
        }else{
            long Result = calculateFactorial(num);
            System.out.println("factorial of" + num + "is:" + Result);
        }
        int meow= 14;
        long res= calculateFactorial(meow);
        System.out.println("factorial of" + meow + "is:" + res);
    }
}
