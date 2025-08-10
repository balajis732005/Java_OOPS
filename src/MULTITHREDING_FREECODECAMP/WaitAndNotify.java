package MULTITHREDING_FREECODECAMP;

/*
WAIT() -> The Current Thread will go into sleep state and return back only when we get the notify from other thread.
NOTIFY() -> This is Notify the Waiting Thread to start it Execution.
 */

public class WaitAndNotify {

    private static final Object LOCK = new Object();

    public static void main(String[] args) {
        Thread one = new Thread(() -> {
            try{
                one();
            } catch(InterruptedException e){
                System.out.println(e.getMessage());
            }
        });

        Thread two = new Thread(() -> {
            try{
                two();
            } catch(InterruptedException e){
                System.out.println(e.getMessage());
            }
        });

        /*
        one.start();
        two.start();
        */

        two.start();
        one.start();

    }
    private static void one() throws InterruptedException{
        synchronized(LOCK){
            System.out.println("Start of Method 1");
            LOCK.notify();
            System.out.println("End of Method 1");
        }
    }
    private static void two() throws InterruptedException{
        synchronized(LOCK){
            System.out.println("Start of Method 2");
            LOCK.wait();
            System.out.println("End of Method 2");
        }
    }
}
