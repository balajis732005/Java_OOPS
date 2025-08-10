package TEMPORARY;

import java.util.Scanner;

public class Primary {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int t=in.nextInt();
        while(t>0){
            int n=in.nextInt();
            String s=n+"";
            fn(s);
            t--;
        }
    }
    static void fn(String s){
        if(s.length()>2){
            if(s.charAt(0)=='1' && s.charAt(1)=='0' && s.charAt(2)!='0'){
                String sec=s.substring(2);
                int val=Integer.parseInt(sec);
                if(val>=2){
                    System.out.println("YES");
                    return;
                }
            }
        }
        System.out.println("NO");
    }
}
