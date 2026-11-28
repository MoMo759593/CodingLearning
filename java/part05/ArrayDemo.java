package part05;

public class ArrayDemo {
    public static void main(String[] args){
        // 方法一 声明 + new 逐个赋值
        double [] marks = new double[5];
        marks[0] = 79;
        marks[1] = 84.5;
        marks[2] = 63;
        marks[3] = 90;
        marks[4] = 98;

        // 方法二 初始化器
        int[] nums = {10, 30, 20, 40};
        
        System.out.println(marks[2]);
        System.out.println(marks.length);

        for (int i = 0; i < marks.length; i++){
            System.out.print(marks[i] + " ");
        }
        System.out.println();

        for (double score : marks){
            System.out.print(score + " ");
        }
        System.out.println();
    }
}
