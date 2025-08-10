package KEYWORDS;
/*
SUPER KEYWORD -> It is used to access the elements of Parent class from Child class
 */
class Par {
    char gender = 'M';
    void print() {
        System.out.println("Parent class");
    }
}

class Dau extends Par {
    char gender = 'F';
    void printGender() {
        System.out.println(super.gender);
    }
    void printChild() {
        System.out.println("Child Class");
    }
    void print() {
        super.print();
    }
}

public class Super_Keyword {
    public static void main(String[] args) {
        Dau ob = new Dau();
        System.out.println(ob.gender);
        ob.printGender();
        ob.printChild();
        ob.print();
    }
}
