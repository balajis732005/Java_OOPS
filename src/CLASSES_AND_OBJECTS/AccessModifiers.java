package CLASSES_AND_OBJECTS;

import java.util.Scanner;
/*
ACCESS MODIFIERS 4 TYPES ->
1.PUBLIC -> WE CAN ACCESS ANYWHERE.
2.PRIVATE -> WE CAN ACCESS ONLY WITHIN TH CLASS.(USE SETTER AND GETTER METHODS)
3.PROTECTED -> WE CAN ACCESS OUTSIDE THE CLASS BUT WITHIN THE PACKAGE ONLY.
4.DEFAULT ->  IF WE GIVE NOTHING THAT IS DEFAULT , WHICH IS ACTS LIKE PUBLIC BUT WE CAN'T ACCESS OUTSIDE THE PACKAGE.
 */
class Appformaccess {
    private String name;
    int rollno;
    public void display() {
        System.out.println(name);
        System.out.println(rollno);
    }
    public void setValues(String str,int num){
        name=str;
        rollno=num;
    }
    public String getValue() {
        return name;
    }
}

public class AccessModifiers {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter string and number : ");
        String username = in.next();
        int number = in.nextInt();
        //By sending data through function by getting user input
        Appformaccess user = new Appformaccess();
        user.setValues(username,number);
        user.display();
        //By sending data in hardcore values
        Appformaccess balaji = new Appformaccess();
        //balaji.name="Balaji";//PRIVATE VARIABLE
        balaji.rollno=19;
        balaji.display();
        //by get function
        String valacc=balaji.getValue();
        System.out.println(valacc);
    }
}
