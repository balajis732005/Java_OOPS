package MULTITHREDING_FREECODECAMP;

/*
PROBLEM WITH SYNCHRONIZED KEYWORD:
-> It will attain a lock only one Thread at the Time Can Access the Method.
-> So , If two non-resource sharable Threads, then the Independent Another Thread will util the First Synchronized Thread is Completed.
-> Every Synchronized Method can able to call only the Another Synchronized Method.
 */

public class ThreadSynchronization {

    private static int counter = 0;

    public static void main(String[] args) {

        Thread one = new Thread(() -> {
            for(int i=0;i<10000;i++){
                incrementCounter();
            }
        });

        Thread two = new Thread(() -> {
            for(int i=0;i<10000;i++){
                incrementCounter();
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

        System.out.println("Final Counter Value : "+counter);
    }

    private synchronized static void incrementCounter(){
        counter++;
    }
}
