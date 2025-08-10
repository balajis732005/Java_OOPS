package KEYWORDS;

class Parent1 {
    final int num =10;
    final void print() {
        System.out.println("Parent class");
    }
    //num =20; -> We can't change the value of final element
}

class Child1 extends Parent1{
    /*
    void print() {

    }
    */
    //We can't change the Final method
}

public class Final_Keyword {
    public static void main(String[] args) {
        Child1 ob = new Child1();
        System.out.println(ob.num);
        ob.print();
    }
}
