package part01;
import java.util.Scanner;
public class SwitchExprDemo {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int month = sc.nextInt();
        int numDays = switch (month){
            case 1, 3, 5, 7, 8, 10, 12 -> 31;
            case 4, 6, 9, 11 -> 30;
            case 2 -> {
                Scanner y = new Scanner(System.in);
                System.out.println("请输入年份");
                int year = y.nextInt();
                y.close();
                yield (year % 4 == 0 && year % 100 != 0) || year % 400 == 0 ? 29 : 28;
            }
            default -> 0;
        };
        System.out.println(month + "月有" + numDays + "天");
        sc.close();
    }    
}
