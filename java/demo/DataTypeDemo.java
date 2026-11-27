package demo;

public class DataTypeDemo {
    public static void main(String[] args){
        double d = .00001005;
        float pi = 3.1415926F;
        long n = 210703_19650610_2451L;
        char c = 'A';
        char m = '\'';
        char c1 = '\u4f60';
        char c2 = '\u597d';
        boolean b = true;

        System.out.println(d);
        System.out.println(pi);
        System.out.println(n);
        System.out.println(c);
        System.out.println(m);
        System.out.println(c1);
        System.out.println(c2);
        System.out.println(b);
        System.out.println(10 < 9);
    }
}
