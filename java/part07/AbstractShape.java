package part07;

public class AbstractShape {
    static abstract class Shape{
        String name;
        public Shape(){}
        public Shape(String name){this.name = name;};
        public abstract double getArea();
        public abstract double getPerimeter();
        public String describe(){
            return name + "面积 = " + getArea();
        }
    }

    static class Circle extends Shape{
        double radius;
        public Circle(double radius){
            super("圆");
            this.radius =radius;
        }
        @Override public double getArea(){return Math.PI * radius * radius ;}
        @Override public double getPerimeter(){return 2 * Math.PI * radius ;}
    }

    static class Rectangle extends Shape{
        double w,h;
        public Rectangle(double w, double h){
            super("矩形");
            this.w = w;
            this.h = h;
        }
        @Override public double getArea(){return w * h ;}
        @Override public double getPerimeter(){return 2 * (w + h);}
    }

    public static void main(String[] args){
        Shape s = new Circle(2);
        System.out.println(s.describe());
        System.out.println(new Rectangle(3,4).describe());
    }
}
