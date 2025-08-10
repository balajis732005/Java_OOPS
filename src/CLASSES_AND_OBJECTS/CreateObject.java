package CLASSES_AND_OBJECTS;

import java.util.Scanner;
class Appform {
    String name;
    int rollno;
    public void display() {
        System.out.println(name);
        System.out.println(rollno);
    }
    public void setValues(String str,int num){
        name=str;
        rollno=num;
    }
}

public class CreateObject {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter string and number : ");
        String username = in.next();
        int number = in.nextInt();
        //By sending data through function by getting user input
        Appform user = new Appform();
        user.setValues(username,number);
        user.display();
        //By sending data in hardcore values
        Appform balaji = new Appform();
        balaji.name="Balaji";
        balaji.rollno=19;
        balaji.display();
    }
}