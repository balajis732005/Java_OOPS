/*
SYNCHRONIZED KEYWORD :
    -> It is used when two process are accessing the same variable or same data.
    -> Here the example shows that Team1, Team2 both increments the variable counter of cake.
    -> The increment() function is in the synchronized state
 */

package MULTI_THREADING;

class CakeCounter {
    int counter = 0;
    public synchronized void increment() {
        counter++;
    }
}

class Team implements Runnable {

    CakeCounter cake = new CakeCounter();

    Team(CakeCounter cake){
        this.cake=cake;
    }

    public void run() {
        for(int i=1;i<=1000;i++){
            cake.increment();
        }
    }
}

public class Synchronized_Keyword {
    public static void main(String[] args) {
        CakeCounter cake = new CakeCounter();
        Thread team1 = new Thread(new Team(cake));
        Thread team2 = new Thread(new Team(cake));
        team1.start();
        team2.start();
        //Here the reason for join() function -> without join() function counter print as 0
        //Because main() method is also a Thread. so it will run simultaneously
        //This Join() waits until other threads to complete
        try{
            team1.join();
            team2.join();
        } catch(Exception e) {
            System.out.println(e.getMessage());
        }
        System.out.println(cake.counter);
    }
}
