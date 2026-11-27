package demo;

// 一元二次方程通解
import java.util.Scanner;
public class LinerEquationin2Unknowns {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入a的值");
        double a = sc.nextDouble();
        System.out.println("请输入b的值");
        double b = sc.nextDouble();
        System.out.println("请输入c的值");
        double c = sc.nextDouble();
        double delta = b*b-4*a*c;
        double result = (-b + Math.sqrt(delta)) / (2*a);
        System.out.println("计算结果是" + result);
        sc.close();
    }
}
