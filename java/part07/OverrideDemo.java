package part07;

public class OverrideDemo {
    static class Parent{
        String lastName = "张";
        int age = 50;
        public void display(){
            System.out.println("父亲 display:姓 = " + lastName + " 年龄 = " + age);
        }
    }

    static class Child extends Parent{
        int age = 20;
        int money = 1000;

        @Override 
        public void display(){
            super.display();
            System.out.println("子类 display:age = " + age);
            System.out.println("父类 age = " + super.age);
        }
    }

    public static void main(String[] args){
        Child son = new Child();
        son.display();
        Parent ref = son;
        ref.display();
        System.out.println(ref.age);
        System.out.println(ref.lastName);
    }
}
