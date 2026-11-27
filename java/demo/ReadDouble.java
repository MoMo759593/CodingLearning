package demo;

import java.util.Scanner;

public class ReadDouble {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个小数：");
        double num = sc.nextDouble();
        int zheng = (int) num;
        double xiao = num - zheng;
        System.out.println("整数部分：" + zheng);
        System.out.println("小数部分：" + xiao);
        sc.close();
    }
}
