/*abstract class animal {
    abstract void sound();
}

class dog extends animal {
    void sound() {
        System.out.println("barking");
    }
}

// main function/* */

class Person {
    String name;
    void displayName() {
        System.out.println("Name: " + name);
    }
}

class Employee extends Person {
    int salary;
    void displaySalary() {
        System.out.println("Salary: " + salary);
    }
}

public class Main{
    public static void main(String[] args) {

        Employee emp = new Employee();

        emp.name = "Arun";
        emp.salary = 25000;

        emp.displayName();
        emp.displaySalary();
    }
}





/*class Shape {

    void draw() {
        System.out.println("Drawing Shape");
    }
}



class Circle extends Shape {

    void draw() {
        System.out.println("Drawing Circle");
    }
}
class Rectangle extends Shape {
    void draw() {
        System.out.println("Drawing Rectangle");
    }
}

public class Main {
    public static void main(String[] args) {

        Shape s1 = new Circle();
        Shape s2 = new Rectangle();

        s1.draw();
        s2.draw();
    }
}


abstract class Vehicle {

    abstract void start();
}

class Car extends Vehicle {

    void start() {
        System.out.println("Car starts with key");
    }
}

class scooty extends Vehicle {

    void start() {
        System.out.println("Bike starts with key");
    }
}

public class Main {
    public static void main(String[] args) {

        Vehicle v1 = new Car();
        Vehicle v2 = new scooty();

        v1.start();
        v2.start();
    }
}/*
 */