package part01;

public class CastDemo {
    public static void main(String[] args){
        double pi = 3.1415926;
        int scaled = (int)(pi * 10000 + 0.5);
        double result = scaled / 10000.0;
        System.out.println(result);
        System.out.println((int)200.5);
        byte b = (byte) 200.5;
        System.out.println(b);
    }
}
