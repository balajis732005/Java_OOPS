package INHERITANCE;

interface Father1 {
    abstract void fn1();
    abstract void fn2();
}

interface Mother1 {
    abstract void fn1();
    abstract void fn2();
}

class Son1 implements Father1,Mother1 {
    public void fn1() {
        System.out.println("FUNCTION 1");
    }
    public void fn2() {
        System.out.println("FUNCTION 2");
    }
}

public class Multiple_Inheritance {
    public static void main(String[] args) {
        Son1 s = new Son1();
        s.fn1();
        s.fn2();
    }
}
