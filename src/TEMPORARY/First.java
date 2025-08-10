package TEMPORARY;

import java.util.*;

public class First {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int t = in.nextInt();
        while(t>0){
            int n=in.nextInt();
            String s=in.next();
            fn(s,n);
            t--;
        }
    }
    static void fn(String s,int n){
        Map<String,Integer> hash = new HashMap<>();
        for(int i=0;i<s.length();i++){
            if(hash.containsKey(s.charAt(i)+"")){
                hash.put(s.charAt(i)+"",hash.get(s.charAt(i)+"")+1);
            }else{
                hash.put(s.charAt(i)+"",1);
            }
        }
        int ans=0;
        for(int i=1;i<=4*n;i++){
            char op=(char)(64+i);
            if(hash.containsKey(op+"")){
                if(hash.get(op+"")>=n){
                    ans+=n;
                }else{
                    ans+=hash.get(op+"");
                }
            }
        }
        System.out.println(ans);
    }
}
