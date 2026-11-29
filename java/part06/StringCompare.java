package part06;

public class StringCompare {
    public static void main(String[] args){
        var s1 = "Hello";
        var s2 = "Hello";
        System.out.println(s1 == s2);

        var s3 = new String("Hello");
        var s4 = new String("Hello");
        System.out.println(s3 == s4);
        System.out.println(s3.equals(s4));

        System.out.println(s3.equals("hello"));
        System.out.println(s3.equalsIgnoreCase("hello"));

        System.out.println("ABC".compareTo("ABE"));
        System.out.println("B".compareTo("A"));
        System.out.println("ABC".compareToIgnoreCase("abc"));
    }
}
