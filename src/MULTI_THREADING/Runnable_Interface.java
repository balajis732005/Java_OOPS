package MULTI_THREADING;

/*
USE OF RUNNABLE INTERFACE -> In case to extends multiple classes in java during like ->
class Cake extends Thread,OurWantClass {

}
Multiple Inheritance is not applicable in java -> so we move on to Runnable Interface Which do all functionalities
of Thread Class.
->
class CakeRun extends OurOwnClass implements Runnable {

}
But there is some changes in syntax
 */

class Desert{
    public int val;
}

class CakeRun extends Desert implements Runnable {

    public void run(){
        System.out.println("Baking of Cake : "+Thread.currentThread().threadId());
        System.out.println("Mixing of Cake : "+Thread.currentThread().threadId());
        System.out.println("Decorating of Cake  : "+Thread.currentThread().threadId());
    }

}

public class Runnable_Interface {
    public static void main(String[] args) {
        for(int i=0;i<5;i++){
            CakeRun cakerun = new CakeRun();
            Thread thread = new Thread(cakerun);
            thread.start();
        }
    }
}
