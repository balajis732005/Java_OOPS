package POLYMORPHISM;

class ContainMethod {
    void display() {
        System.out.println("This is no Arguments");
    }
    void display(int a) {
        System.out.println(a);
    }
    void display(int a,int b) {
        System.out.println(a+" "+b);
    }
    void display(String s) {
        System.out.println(s);
    }
}

public class MethodOverloading {
    public static void main(String[] args) {
        ContainMethod obj = new ContainMethod();
        obj.display();
        obj.display(5);
        obj.display(5,10);
        obj.display("Balaji");
    }
}
