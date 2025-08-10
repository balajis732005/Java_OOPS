package TEMPORARY;

import java.util.Scanner;

public class Party {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter No.of Friends : ");
        int n = in.nextInt();
        int[] dp = new int[n+1];
        dp[1]=1;
        dp[2]=2;
        for(int i=3;i<=n;i++){
            dp[i]=dp[i-1]+((i-1)*dp[i-2]);
        }
        System.out.println("MINE : "+dp[n]);
        System.out.println("SANJAY : "+(n*(n+1))/2);
    }
}
