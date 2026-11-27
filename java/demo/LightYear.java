package demo;

// 比对 25/4 的不同结果
public class LightYear {
    public static void main(String[] args){
        int speed = 300000;
        long seconds = 365 * 24 * 3600;
        long distance = speed * seconds;
        System.out.println("一光年的距离是" + distance);
    }
}
