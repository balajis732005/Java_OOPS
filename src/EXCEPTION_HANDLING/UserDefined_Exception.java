package EXCEPTION_HANDLING;
/*
USER-DEFINED EXCEPTION -> We can extend the 'Exception' to create the User-defined Exception.
And Use 'throws' Keyword in that function of Exception occur

THROWS KEYWORD -> This we can give Multiple Exceptions in the definition of Method.
               -> This will maintain whether Exception is Occur in that Whole Method.
               -> For User-Defined Exception , this 'throws' keyword is must.
 */
class UserDefined extends Exception {
    String msg;
    UserDefined(String str) {
        super(str);
    }
}

public class UserDefined_Exception {
    public static void main(String[] args) {
        try{
            throwerror(17);
        }
        catch(UserDefined U){
            System.out.println(U);
            System.out.println(U.getMessage());
        }
        catch(ArithmeticException E){
            System.out.println(E);
            System.out.println(E.getMessage());
        }
    }
    static void throwerror(int age) throws UserDefined,ArithmeticException{
        if(age<18){
            throw new UserDefined("Age Invalid");
        }
        else{
            throw new ArithmeticException("Age Valid");
        }
    }
}
