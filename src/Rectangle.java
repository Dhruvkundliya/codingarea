public class Rectangle implements Shape {
    int length=9;
    int breadth=7;
    @Override
    public void area() {
        System.out.println(length*breadth);
    }
    public static void main(String[]args){
        Rectangle r1=new Rectangle();
        r1.area();
    }
}
