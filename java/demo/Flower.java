package demo;

public class Flower {
    public static void isFlower(int num){
        int num01 = num % 10;
        int num02 = num / 10 % 10;
        int num03 = num / 100;
        if (num01 * num01 * num01 + num02 * num02 * num02 + num03 * num03 * num03 == num){
            System.out.print(num + " ");
        }
    }
    public static void main(String[] args){
        for (int i = 100; i < 1000; i++){
            isFlower(i);
        }
    }
}
