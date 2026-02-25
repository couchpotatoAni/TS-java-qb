//Write a program to find the sum of all even numbers between 1 and 100 using a while
//loop.
public class m1_q5 {
    public static void main(String[] args){
        int sum=0;
        int n=2;
        while(n<=100){
            sum +=n;
            n+=2;
        }
        System.out.println("the sum is:" +sum);
    }
}
