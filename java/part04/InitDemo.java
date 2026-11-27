package part04;

public class InitDemo {
    static int s = 10;
    int x = 100;

    {
        x = 60;
        System.out.println("初始化块中 x = " + x);
    }

    static {
        s = 99;
        System.out.println("静态块中 s = " + s);
    }

    public InitDemo(){
        x = 58;
        System.out.println("构造方法中 x = " + x);
    }

    public static void main(String[] args){
        System.out.println("main开始");
        InitDemo d = new InitDemo();
        InitDemo d2 = new InitDemo();
        System.out.println("对象创建后 x = " + d.x + ",s = " + s);
    }
}
