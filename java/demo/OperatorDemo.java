package demo;

public class OperatorDemo {
    public static void main(String[] args){
        int x = 5;
        int y = 2;

        System.out.println(x / y);
        System.out.println(x % y);
        System.out.println(10 % 3);
        System.out.println(-10 % 3);
        System.out.println(10 % -3);
        System.out.println(-10 % -3);

        System.out.println("sum = " + 1 + 2 + 3);
        System.out.println("sum = " + (1 + 2 + 3));
        // + - ++ --
        // y = ++ x;
        y = x++;
        System.out.println(x);
        System.out.println(y);
    }
}
