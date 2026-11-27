package part04;

public class RecursionDemo {
    static long factor(int n){
        if (n <= 0) return 1;
        return n * factor(n - 1);
    }
    static long fib(int n){
        if (n == 1 || n == 2) return 1;
        return fib(n - 1) + fib(n - 2);
    }
    public static void main(String[] args){
        System.out.println("5！ = " + factor(5));
        for (int i = 1; i <= 15; i++){
            System.out.print(fib(i) + " ");
        }
        System.out.println();
        long t1 = System.currentTimeMillis();
        System.out.println("fib(45) = " + fib(45));
        long t2 = System.currentTimeMillis();
        System.out.println("耗时" + (t2 - t1) + "ms");
    }
}
