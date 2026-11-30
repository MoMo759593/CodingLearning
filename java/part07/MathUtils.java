package part07;

public class MathUtils{
    private MathUtils(){}
    
    public static boolean isPrime(int n){
        if (n < 2) return false;
        for (int d = 2; d * d <= n; d++){
            if (n % d == 0) return false;
        }
        return true;
    }

    public static boolean isPalindrome(int n){
        String s = String.valueOf(n);
        int low = 0, high = s.length() - 1;
        while (low < high){
            if (s.charAt(low) != s.charAt(high)) return false;
            low++; high--;
        }
        return true;
    }

    public static void main(String[] args){
        System.out.println(MathUtils.isPrime(97));
        System.out.println(MathUtils.isPalindrome(12321));
    }
}