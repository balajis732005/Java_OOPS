package EXCEPTION_HANDLING;
/*
FINALLY BLOCK -> It will always must be Executed finally.
 */
public class Finally_Block {
    public static void main(String[] args) {
        int a=5;
        int b=0;
        try{
            System.out.println(a/b); // Divison by Zero Exception
        }
        //The exception is thrown by try and that will catch by catch block by ArithmeticException class we create and object E.
        //If we know what exception is thrown we give that specific class like 'ArithmeticException'.
        //If we Don't Know mean we can give 'Exception' class.
        catch(ArithmeticException E){
            System.out.println("b is 0");
        }
        finally{
            System.out.println("Finally");
        }
        System.out.println("END");
    }
}
