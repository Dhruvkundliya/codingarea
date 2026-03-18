import java.util.Scanner;

public class Circle implements Shape{
    int r=9;

    @Override
    public void area() {
        System.out.println(3.14*r*r);
    }

public static void main(String[]args) {
        Circle c1=new Circle();
        c1.area();
    }
}