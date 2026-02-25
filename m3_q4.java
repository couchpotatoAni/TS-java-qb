//Write a program to demonstrate the difference between method overloading and
//method overriding.

class Calculator {
    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }
}
class Animal {

    void sound() {
        System.out.println("Animal makes a sound");
    }
}

class Dog extends Animal {
    @Override
    void sound() {
        System.out.println("Dog barks");
    }
}
public class m3_q4 {
    public static void main(String[] args){
        Calculator calc = new Calculator();
        System.out.println("Sum of 2 numbers: " + calc.add(20, 15));
        System.out.println("Sum of 3 numbers: " + calc.add(10, 20, 50));
        Animal hi = new Dog();
        hi.sound();
    }
}
