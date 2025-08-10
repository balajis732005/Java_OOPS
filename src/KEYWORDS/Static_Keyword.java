package KEYWORDS;
/*
STATIC KEYWORD -> We can Access the Elements of class without creating Instance(Object) for that.
               -> We just Access by its class name (<classname>.method or variable) .
               -> If change any value in parent class , then it will also affect the child class if that is static.
               -> It denotes Static elements are stored in separate which is not Instance for Inherited child classes.
 */
class Parent {
    static int age = 50;
    static void print() {
        System.out.println("Static Function");
    }
}

class Child extends Parent {
    char gender = 'F';
}

public class Static_Keyword {
    public static void main(String[] args) {
        System.out.println(Parent.age);
        System.out.println(Child.age);
        Parent.print();
        Parent.age = 60;
        System.out.println(Parent.age);
        System.out.println(Child.age);
    }
}
