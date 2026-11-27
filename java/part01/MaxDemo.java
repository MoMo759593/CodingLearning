package part01;
import java.util.Scanner;
public class MaxDemo {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int y = sc.nextInt();
        int z = sc.nextInt();
        int max = x;
        if (y > max) max = y;
        if (z > max) max = z;
        System.out.println("最大的数是" + max);
        sc.close();
    }
}
