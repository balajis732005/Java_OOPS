package CLASSES_AND_OBJECTS;

public class BasicClass {
    String name;
    int rollno;

    public void display() {
        System.out.println(name);
        System.out.println(rollno);
    }

    public static void main(String[] args) {
        BasicClass balaji = new BasicClass();
        balaji.name="Balaji";
        balaji.rollno=19;
        balaji.display();
    }
}
