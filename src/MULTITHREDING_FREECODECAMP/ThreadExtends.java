package MULTITHREDING_FREECODECAMP;

/*
Implementing Runnable Vs Extending Thread class
Which approach is better?
If we extend Thread then we can't extend any other class, usually a big disadvantage.
However, a class may implement more than one interface, so while using Implements Runnable approach there is
no restriction to extension of class now or in the future.
 */

public class ThreadExtends {
    public static void main(String[] args) {
        Thread1 th1 = new Thread1();
        Thread2 th2 = new Thread2();

        th1.start();
        th2.start();

    }
}

class Thread1 extends Thread{

    @Override
    public void run(){
        for(int i=0;i<10;i++){
            System.out.println("Thread 1 : "+i);
        }
    }
}

class Thread2 extends Thread{

    @Override
    public void run(){
        for(int i=0;i<20;i++){
            System.out.println("Thread 2 : "+i);
        }
    }
}
