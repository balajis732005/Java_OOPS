package INHERITANCE;

class Father {
    char gender = 'M';
    void print() {
        System.out.println("I am Parent class");
    }
}

class Son extends Father {

}

public class SingleLevel_Inheritance {
    public static void main(String[] args) {
        Son ob=new Son();
        System.out.println(ob.gender);
        ob.print();
    }
}
