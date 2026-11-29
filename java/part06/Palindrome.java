package part06;
import java.util.Scanner;
public class Palindrome {
    static boolean isPalindrome(String s){
        int low = 0;
        int high = s.length() - 1;
        while (low < high){
            if (s.charAt(low) != s.charAt(high))
                return false;
            low++;
            high--;
        }
        return true;
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个字符串");
        String s = sc.nextLine();
        System.out.println(s + (isPalindrome(s) ? "是回文" : "不是回文"));
        sc.close();
    }
}
