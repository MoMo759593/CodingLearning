package part01;
import java.util.Scanner;
// 二元一次方程组，以行列式算法计算
public class LinearEquation {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("请依次输入a~f");
        double a = sc.nextDouble();
        double b = sc.nextDouble();
        double c = sc.nextDouble();
        double d = sc.nextDouble();
        double e = sc.nextDouble();
        double f = sc.nextDouble();
        double det = a * d - b * c;
        if(det == 0){
            System.out.println("方程组无解");
        }else{
            double x = (e * d - b * f) / det;
            double y = (a * f - e * c) / det;
            System.out.println("x = " + x + ", y = " + y);
        }
        sc.close();
    }
}
