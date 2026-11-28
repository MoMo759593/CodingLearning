package part05;
import java.util.Arrays;
public class ArraysDemo {
    public static void main(String[] args){
        int[] a = {1,5,7,3,8,2};

        int[] b = Arrays.copyOf(a, a.length);
        int[] c = Arrays.copyOf(a, 3);
        int[] d = Arrays.copyOfRange(a, 2, 5);

        Arrays.sort(a);
        System.out.println(Arrays.toString(a));

        int idx = Arrays.binarySearch(a, 5);
        int miss = Arrays.binarySearch(a, 4);

        int[] e = {1,2,3};
        int[] f = {1,2,3};
        System.out.println(e == f);
        System.out.println(Arrays.equals(e, f));

        Arrays.fill(e, 47);
        Arrays.fill(f, 1, 2, 9);
        System.out.println(Arrays.toString(e) + " " + Arrays.toString(f));
    }    
}
