public class Triangle implements Shape {
        int height=3;
        int base=9;
        public void area() {
            System.out.println(base*height/2);
        }
        public static void main(String[]args){
            Triangle t1=new Triangle();
            t1.area();
        }
    }