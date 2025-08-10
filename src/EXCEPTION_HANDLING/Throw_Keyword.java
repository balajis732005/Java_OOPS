package EXCEPTION_HANDLING;
/*
It will throw a Pre-defied exception by user convenient.
 */
public class Throw_Keyword {
    public static void main(String[] args) {
        try{
            method(12);
        }
        catch(ArithmeticException E){
            System.out.println(E);
            System.out.println(E.getMessage());
        }
    }
    static void method(int age){
        if(age<18){
            throw new ArithmeticException("Age Invalid LEss than 18");
        }
    }
}
