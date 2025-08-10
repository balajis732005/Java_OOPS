package MULTITHREDING_FREECODECAMP;

import java.util.ArrayList;
import java.util.List;

class Operation{

    private Integer sequence;
    private final Integer maxi;
    private final Integer mini;
    private final List<Integer> container;

    private static final Object LOCK = new Object();

    Operation(Integer mini,Integer maxi){
        this.sequence = 0;
        this.maxi = maxi;
        this.mini = mini;
        this.container = new ArrayList<>();
    }

    public void produce() throws InterruptedException{
        synchronized (LOCK){
            while(true){
                if(container.size() == maxi){
                    System.out.println("Container is Full!");
                    LOCK.wait();
                }else{
                    this.container.add(this.sequence);
                    System.out.println(this.sequence+" - Added to Container.");
                    this.sequence++;
                    LOCK.notify();
                }
                Thread.sleep(100);
            }
        }
    }

    public void consume() throws InterruptedException{
        synchronized (LOCK){
            while(true){
                if(container.size() == mini) {
                    System.out.println("Container is Empty!");
                    LOCK.wait();
                }else{
                    Integer rem = this.container.remove(0);
                    System.out.println(rem+" - Removed From Container");
                    LOCK.notify();
                }
                Thread.sleep(100);
            }
        }
    }

}

public class ProducerConsumer {
    public static void main(String[] args) {
        Operation op = new Operation(0,5);
        Thread producer = new Thread(() -> {
            try{
                op.produce();
            }catch(InterruptedException e){
                System.out.println(e.getMessage());
            }
        });

        Thread consumer = new Thread(() -> {
            try{
                op.consume();
            }catch(InterruptedException e){
                System.out.println(e.getMessage());
            }
        });

        consumer.start();
        producer.start();
    }
}
