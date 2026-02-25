//Write a program that uses a default constructor and a parameterized constructor to
//initialize objects of a class Student.

class Student {

    String name;
    int age;
    Student() {
        name = "Aloo";
        age = 20;
    }
    Student(String meh, int yay) {
        name = meh;
        age = yay;
    }
    void display() {
        System.out.println("Name: " + name + ", Age: " + age);
    }
}

public class m2_q4 {
    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student("Bro", 22);
        System.out.println("Student created using Def Constructor:");
        s1.display();

        System.out.println("\nStudent created using Parameterized Constructor:");
        s2.display();
    }
}
