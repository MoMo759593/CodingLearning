package part04;

public class Discount {
    private int value;

    private Discount(int value){
        this.value = value;
    }
    public int getValue(){return value;}

    public static Discount createSmallCustomerDiscount(){
        return new Discount(10);
    }
    public static Discount createBigCustomerDiscount(){
        return new Discount(12);
    }

    public static void main(String[] args){
        Discount d = Discount.createBigCustomerDiscount();
        System.out.println(d.getValue());
    }
}
