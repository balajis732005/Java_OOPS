package INHERITANCE;
/*
Combination other Types of Inheritance is called HYBRID INHERITANCE.
 */
class FirstFather1 {
    char gender = 'M';
    void print() {
        System.out.println("I am Parent class");
    }
}

class FirstSon1 extends FirstFather1 {
    char gender = 'M';
}

class SecondDaughter1 extends FirstFather1 {
    char gender = 'F';
}

class GrandDaughter extends SecondDaughter1 {
    void print() {
        System.out.println("I am GrandDaughter");
    }
}

public class Hybrid_Inheritance {
    public static void main(String[] args) {
        FirstSon1 s1 = new FirstSon1();
        System.out.println(s1.gender);
        s1.print();

        SecondDaughter1 d2 = new SecondDaughter1();
        System.out.println(d2.gender);
        d2.print();

        GrandDaughter gd = new GrandDaughter();
        System.out.println(gd.gender);
        gd.print();
    }
}
