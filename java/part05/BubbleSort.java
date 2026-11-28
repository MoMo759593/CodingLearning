package part05;

public class BubbleSort {
    static void bubbleSort(int[] a){
        for (int i = 0; i < a.length - 1; i++){
            for (int j = 0; j < a.length - i - 1; j++){
                if (a[j] > a[j + 1]){
                    int t = a[j];
                    a[j] = a[j + 1];
                    a[j + 1] = t;
                }
            }
            System.out.print("第" + (i + 1) + "次");
            for (int v : a) System.out.print(v + " ");
            System.out.println();
        }
    }

    public static void main(String[] args){
        int[] nums = {75,53,32,12,46,199,17,54};
        bubbleSort(nums);
    }
}
