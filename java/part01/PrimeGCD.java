package part01;

public class PrimeGCD {
    // 判断素数
    static boolean isPrime(int n){
        if (n < 2) return false;
        for (int d = 2; d * d <= n; d++){
            if (n % d == 0) return false;
        }
        return true;
    }

    //最大公约数
    static int gcd(int m, int n){
        int g = 1;
        for (int k = 2; k <= m && k <= n; k++){
            if (m % k == 0 && n % k == 0) g = k;
        }
        return g; 
    }

    public static void main(String[] args){
        int count = 0, n = 2;
        while (count < 50){
            if (isPrime(n)){
                count++;
                System.out.print(n + " ");
                if (count % 10 == 0) System.out.println();
            }
            n++;
        }
        System.out.println("gcd(24,36) = " + gcd(24,36));
    }
}
