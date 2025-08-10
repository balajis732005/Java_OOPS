package TEMPORARY;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class MakeAllEqual {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int t=in.nextInt();
        while(t>0) {
            int n = in.nextInt();
            int[] arr = new int[n];
            for(int i=0;i<n;i++){
                arr[i] = in.nextInt();
            }
            Map<Integer,Integer> map = new HashMap<>();
            for(int i=0;i<n;i++){
                if(map.containsKey(arr[i])){
                    map.put(arr[i],map.get(arr[i])+1);
                }else{
                    map.put(arr[i],1);
                }
            }
            int maxi=0;
            for(Map.Entry<Integer,Integer> h : map.entrySet()){
                maxi=Math.max(maxi,h.getValue());
            }
            System.out.println(n-maxi);
            t--;
        }
    }
}
