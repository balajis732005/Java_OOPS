package MULTI_THREADING;

class Operation extends Thread{
    public void run(){
        System.out.println("Operation 1 : "+Operation.currentThread().threadId());
        System.out.println("Operation 2 : "+Operation.currentThread().threadId());
        System.out.println("Operation 3 : "+Operation.currentThread().threadId());
    }
}

public class Method_MultiThreading {
    public static void main(String[] args) {
        for(int i=0;i<5;i++){
            try{
                if(i==2){
                    Thread.sleep(5000);
                    System.out.println("Sleep for 5s for Thread 2");
                }
            } catch(Exception e) {
                System.out.println(e.getMessage());
            }
            Operation op = new Operation();
            op.start();
        }
        System.out.println("Outside For Loop");
    }
}
