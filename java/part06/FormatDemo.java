package part06;

public class FormatDemo {
    public static void main(String[] args){
        System.out.printf("year = |%6d|%n", 2017);
        System.out.printf("|%8.3f|%n", 2017.1234);
        System.out.printf("|%10.2e|%n", 123.567);
        byte b = 65;
        System.out.printf("b = %c%n", b);
        System.out.printf("%s 今年 %d 岁%n", "小明", 18);

        String s = null;
        System.out.printf("%b %b %b%n", true, s, 0);

        String line = String.format("|%-8.2f|", 3.14159);
        System.out.println(line);
    }
}
