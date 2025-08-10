package EXCEPTION_HANDLING;
/*
If we know there will multiple Exceptions Happens mean we use Multiple Catch Block
 */
public class Multiple_Catch_Block {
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
        catch(Exception H){
            System.out.println("Second Exception");
        }
        System.out.println("END");
    }
}
