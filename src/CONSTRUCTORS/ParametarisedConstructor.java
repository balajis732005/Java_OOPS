package CONSTRUCTORS;

class Samplepara {
    int regno;
    int mark;
    Samplepara(int val1,int val2) {
        System.out.println("This is Parameterised Constructor");
        regno=val1;
        mark=val2;
    }
}

public class ParametarisedConstructor {
    public static void main(String[] args) {
        Samplepara my = new Samplepara(90,70);
        System.out.println(my.regno);
        System.out.println(my.mark);
    }
}
