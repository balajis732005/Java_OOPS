package INHERITANCE;

class GrandFather {
    char gender = 'M';
    void print() {
        System.out.println("I am Parent class");
    }
}

class Mother extends GrandFather {
    char gender = 'F';
}

class Daughter extends Mother {

}

public class MultiLevel_Inheritance {
    public static void main(String[] args) {
        Daughter ob = new Daughter();
        Mother m = new Mother();
        System.out.println(ob.gender);
        ob.print();
    }
}
