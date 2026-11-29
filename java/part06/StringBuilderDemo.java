package part06;

public class StringBuilderDemo {
    public static void main(String[] args){
        var ss = new StringBuilder("Hello");
        System.out.println(ss.length());
        System.out.println(ss.capacity());

        ss.append("Java");
        System.out.println(ss);
        ss.insert(5,",");
        System.out.println(ss);
        ss.replace(6,10,"World!");
        System.out.println(ss);
        ss.reverse();
        System.out.println(ss);
        ss.setCharAt(0,'h');
        System.out.println(ss);

        StringBuilder sb = new StringBuilder();
        for (int i = 1;i <= 5;i++) sb.append(i).append(",");
        System.out.println(sb);
    }
}
