package MULTI_THREADING;

class Cake extends Thread{
    public void run(){
        System.out.println("Baking of Cake : "+Cake.currentThread().threadId());
        System.out.println("Mixing of Cake : "+Cake.currentThread().threadId());
        System.out.println("Decorating of Cake  : "+Cake.currentThread().threadId());
    }
}


public class BasicTread {
    public static void main(String[] args) {
        System.out.println("RUN PARALLEL : \n");
        for(int i=0;i<5;i++){
            Cake obj = new Cake();
            obj.start();
        }
//        System.out.println("RUN NORMAL SERIAL : \n");
//        for(int i=0;i<5;i++){
//            Cake obj = new Cake();
//            obj.run();
//        }
    }
}
