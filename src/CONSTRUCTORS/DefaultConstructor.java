package CONSTRUCTORS;

class Sample {
    int regno;
    int mark;
    Sample() {
        System.out.println("This is Default Constructor");
        regno=19;
    }
}

public class DefaultConstructor {
    public static void main(String[] args) {
        Sample my = new Sample();
        System.out.println(my.regno);
        System.out.println(my.mark);
    }
}
