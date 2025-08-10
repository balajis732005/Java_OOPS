package MULTITHREDING_FREECODECAMP;

/*
Custom will only applied for shared resource Threads only .
So this will solve the Synchronization Problem.
 */

public class CustomLockSynchronize {

    private static int counter1 = 0;
    private static int counter2 = 0;

    private static final Object lock1 = new Object();
    private static final Object lock2 = new Object();

    public static void main(String[] args) {

        Thread one = new Thread(() -> {
            for(int i=0;i<10000;i++){
                increment1();
            }
        });

        Thread two = new Thread(() -> {
            for(int i=0;i<10000;i++){
                increment2();
            }
        });

        one.start();
        two.start();

        try{
            one.join();
            two.join();
        } catch(InterruptedException e){
            System.out.println(e.getMessage());
        }

        System.out.println("Final Counter Value : "+counter1+" --- "+counter2);
    }

    private static void increment1() {
        synchronized (lock1){
            counter1++;
        }
    }

    private static void increment2() {
        synchronized (lock2){
            counter2++;
        }
    }
}
