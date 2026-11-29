package part06;
import java.util.Scanner;
public class Encryption {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("请输入一个字符串");
        String str = sc.nextLine();
        StringBuilder ss = new StringBuilder(str);

        for (int i = 0; i < ss.length(); i++){
            char c = ss.charAt(i);
            boolean isLetter = c >= 'A' && c <= 'Z' || c >= 'a' && c <= 'z';
            if (isLetter){
                if (c > 'U' && c < 'Z' || c > 'u' && c < 'z'){
                    c = (char)(c - 21);
                }else{
                    c = (char)(c + 5);
                }
            }
            ss.setCharAt(i,c);
        }
        System.out.println("加密后 " + ss);
        sc.close();
    }
}
