package ABSTRACTION;

//ABSTRACT CLASS -> We Can't Create Instance(object) for this.
//               -> We can access its elements by Inherit that with another class.
abstract class Computer {
    void turnOff() {
        System.out.println("Computer OFF");
    }
    abstract void turnOn();
    //ABSTRACT METHOD -> The Abstract Method must be defined in Inherited class
}

class Lenovo extends Computer {
    void turnOn() {
        System.out.println("Lenovo ON");
    }
    void turnOff() {
        System.out.println("Lenovo OFF");
    }
}

class Dell extends Computer {
    void turnOn() {
        System.out.println("Dell ON");
    }
}

public class Abstract_Class_Method {
    public static void main(String[] args) {
        Lenovo l =  new Lenovo();
        l.turnOn();
        l.turnOff();

        Dell d =new Dell();
        d.turnOn();
        d.turnOff();
    }
}
