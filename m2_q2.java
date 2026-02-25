//Write a program with a method that checks whether a given string is a palindrome.

public class m2_q2 {
    public static boolean isPalindrome(String str){
        if (str == null || str.isEmpty()){
            return true;
        }
        String clean= str.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        int left=0;
        int right= clean.length()-1;
        while (left<right){
            if(clean.charAt(left) != clean.charAt(right)){
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
    public static void main(String[] args){
        String t1 = "malayalam";
        String t2 = "bro";
        String t3 = "wow mom wow";

        System.out.println("\"" + t1 + "\" is a palindrome: " + isPalindrome(t1));
        System.out.println("\"" + t2 + "\" is a palindrome: " + isPalindrome(t2));
        System.out.println("\"" + t3 + "\" is a palindrome: " + isPalindrome(t3));
    }
}
