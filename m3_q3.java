//Write a program to demonstrate polymorphism using method overriding with a base
//class Shape and derived classes Circle and Rectangle.

class Shape {
    void draw() {
        System.out.println("Drawing a Shape");
    }
}
class Circle extends Shape {

    @Override
    void draw() {
        System.out.println("Drawing a Circle");
    }
}
class Rectangle extends Shape {

    @Override
    void draw() {
        System.out.println("Drawing a Rectangle");
    }
}
public class m3_q3 {
    public static void main(String[] args){
       Shape m1= new Circle();
       Shape m2= new Rectangle();
       m1.draw();
       m2.draw();
    }
}
