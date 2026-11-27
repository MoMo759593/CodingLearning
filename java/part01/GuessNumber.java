package part01;
import java.util.Scanner;
public class GuessNumber {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int magin = (int) (Math.random() * 101) + 100;
        System.out.println("请输入你猜的数字");
        int guess = sc.nextInt();
        int count = 1;
        while (guess != magin){
            if (guess > magin){
                System.out.println("数字太大，请重猜");
            }else{
                System.out.println("数字太小，请重猜");
            }
            guess = sc.nextInt();
            count += 1;
        }
        System.out.println("恭喜你，猜对了\n您猜了" + count + "次");
        sc.close();
    }
}
