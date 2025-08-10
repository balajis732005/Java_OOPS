package INHERITANCE;

class Animal {
    int noofLegs = 4;
    public static void eat() {
        System.out.println("I am Eating");
    }
    public static void walk() {
        System.out.println("I am Walking");
    }
}

class dog extends Animal {
    boolean bark = true;
    public static void eat() {
        System.out.println("I am Eating Child");
    }
}

public class BasicInheritance {
    public static void main(String[] args) {
        dog mydog = new dog();
        System.out.println(mydog.bark);
        mydog.eat();
        mydog.walk();
    }
}
