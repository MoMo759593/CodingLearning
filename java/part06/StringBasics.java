package part06;

public class StringBasics {
    public static void main(String[] args){
        var s = "Java is cool";
        System.out.println(s.length());
        System.out.println(s.substring(5,7));
        System.out.println(s.substring(8));
        System.out.println(s.charAt(6));
        System.out.println(s.indexOf('a'));
        System.out.println(s.toUpperCase());
        System.out.println(s.isEmpty());

        s.replace('a', 'A');
        System.out.println(s);
        s = s.replace('a', 'A');
        System.out.println(s);

        String t = " Hello ";
        System.out.println("[" + t.trim() + "]");
        System.out.println("编写一次，".concat("到处运行。"));

        char[] cs = "中国ΠαMN".toCharArray();
        String s2 = new String(cs,0,4);
        System.out.println(s2);
    }
}
