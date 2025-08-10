package STREAM_API;

import java.util.Arrays;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.stream.Stream;

public class Arrays_Stream {
    public static void main(String[] args) {
        //ARRAY TO STREAM
        int[] arr = {1,2,3,4,5,6,7,8,9,0};
        Stream<Integer> streamInt = Arrays.stream(arr).boxed();
        System.out.println(streamInt);

        //STREAM TO INTEGER
        Integer[] warpArr = streamInt.toArray(Integer[]::new);
        System.out.println(Arrays.toString(warpArr));

        //AVERAGE OF ARRAY
        OptionalDouble avg = Arrays.stream(arr).average();
        System.out.println(avg);

        //MAXIMUM IN ARRAY
        OptionalInt maxi=Arrays.stream(arr).max();
        int maximum=maxi.orElse(-1);
        System.out.println(maximum);

        //MINIMUM IN ARRAY
        OptionalInt mini=Arrays.stream(arr).min();
        int minimum=mini.orElse(-1);
        System.out.println(minimum);

        //SUMMATION IN ARRAY
        int summation=Arrays.stream(arr).sum();
        System.out.println(summation);

        //FILTER IN ARRAY
        int[] filteredArr = Arrays.stream(arr).filter(i -> i%2==0).toArray();
        System.out.println(Arrays.toString(filteredArr));
        Integer[] filteredWrapArr = Arrays.stream(arr).boxed().filter(i -> i%2==0).toArray(Integer[]::new);
        System.out.println(Arrays.toString(filteredWrapArr));

    }
}
