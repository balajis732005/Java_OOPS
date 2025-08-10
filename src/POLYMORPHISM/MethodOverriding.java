package POLYMORPHISM;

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
    //We Have Override the field 'noofLegs' from parent class Animal
    int noofLegs = 6;
    //We have Override the method eat() , first preference to child class only
    public static void eat() {
        System.out.println("Dog is Eating");
    }
    //We have Override the method walk() , first preference to child class only
    public static void walk() {
        System.out.println("Dog is walking");
    }
}

public class MethodOverriding {
    public static void main(String[] args) {
        dog mydog = new dog();
        System.out.println(mydog.bark);
        mydog.eat();
        mydog.walk();
    }
}
