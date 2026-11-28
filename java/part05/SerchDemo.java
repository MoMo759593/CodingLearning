package part05;

public class SerchDemo {
    // 线性查找
    static int linearSearch(int[] a, int key){
        for (int i = 0; i < a.length; i++)
            if (a[i] == key) return i;
        return -1;
    }

    // 二分查找 必须已升序排序
    static int binarySearch(int[] a, int key){
        int low = 0, high = a.length - 1;
        while (high >= low){
            int mid = (low + high) / 2;
            if (key < a[mid]){
                high = mid - 1;
            }else if(key == a[mid]){
                return mid;
            }else{
                low = mid + 1;
            }
        }
        return -low - 1;
    }

    public static void main(String[] args){
        int[] a ={12,17,32,46,53,54,75,199};
        System.out.println(linearSearch(a, 53));
        System.out.println(binarySearch(a, 53));
        System.out.println(binarySearch(a, 40));
    }
}
