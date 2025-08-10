package INHERITANCE;

class FirstFather {
    char gender = 'M';
    void print() {
        System.out.println("I am Parent class");
    }
}

class FirstSon extends FirstFather {
    char gender = 'M';
}

class SecondDaughter extends FirstFather {
    char gender = 'F';
}

public class Heirarchical_Inheritance {
    public static void main(String[] args) {
        FirstSon s1 = new FirstSon();
        System.out.println(s1.gender);
        s1.print();

        SecondDaughter d2 = new SecondDaughter();
        System.out.println(d2.gender);
        d2.print();
    }
}
