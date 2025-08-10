package INTERFACE;
/*
INTERFACE -> Contain Only Abstract Classes.
          -> It can be Implemented with class.
 */
interface Sample {
    abstract void fn1();
    abstract void fn2();
}

class Inter implements Sample {
    //The Abstract Method form Interface Should br public.
    public void fn1() {
        System.out.println("Function 1");
    }
    public void fn2() {
        System.out.println("Function 2");
    }
}

public class BasicInterface {
    public static void main(String[] args) {
        Inter ob = new Inter();
        ob.fn1();
        ob.fn2();
    }
}
