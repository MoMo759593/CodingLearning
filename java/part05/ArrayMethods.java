package part05;

public class ArrayMethods {
    // 求和
    static double sumArray(double[] a){
        double sum = 0;
        for (double v : a) sum += v;
        return sum;
    }

    // 反转数组
    static int[] reverse(int[] list){
        int[] result = new int[list.length];
        for (int i = 0, j = result.length - 1; i < list.length; i++, j--)
            result[j] = list[i];
        return result;
    }

    // 可变参数
    static double average(double... valuse){
        double sum = 0;
        for (double v : valuse) sum += v;
        return sum / valuse.length;
    }

    public static void main(String[] args){
        double[] marks = {79, 84.5, 63, 90, 98};
        System.out.println("总和 = " + sumArray(marks));

        int[] list = {6, 7, 8, 9, 10};
        int[] r = reverse(list);
        for (int v : r) System.out.print(v + " ");
        System.out.println();

        System.out.println(average(60,70,86));
        System.out.println(average(1,2,3,4));
    }
}
