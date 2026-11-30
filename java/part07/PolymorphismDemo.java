package part07;

import part07.AbstractShape.*;

public class PolymorphismDemo {
    static double sumArea(Shape[] shapes){
        double sum = 0;
        for (Shape s : shapes){
            System.out.println(s.name + " -> " + s.getArea());
            sum += s.getArea();
        }
        return sum;
    }

    public static void main(String[] args){
        Shape[] shapes = new Shape[4];
        shapes[0] = new Circle(1);
        shapes[1] = new Rectangle(1, 2);
        shapes[2] = new Circle(3);
        shapes[3] = new Rectangle(2,2);

        System.out.printf("总面积 = %.2f%n",sumArea(shapes));

        Shape s = shapes[1];
        System.out.println(s instanceof Rectangle);
        System.out.println(s instanceof Shape);
        System.out.println(s instanceof Circle);

        if (s instanceof Rectangle){
            Rectangle r = (Rectangle) s;
            System.out.println("宽 = " + r.w);
        }
    }
}
