package COLLECTIONS;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

public class Collections_Interface {
    public static void main(String[] args) {
        Collection<Integer> col1 = new ArrayList<>();
        col1.add(1);
        col1.add(2);
        col1.add(3);
        System.out.println(col1.getClass());
        System.out.println(col1);
        System.out.println(col1.size());
        System.out.println(col1.contains(3));
        List<Integer> lis1 = Arrays.asList(1,2);
        System.out.println(col1.containsAll(lis1));
        Integer[] arr1 = col1.toArray(new Integer[col1.size()]);
        System.out.println(Arrays.toString(arr1));
        col1.add(4);
        System.out.println(col1+" "+Arrays.toString(arr1));
        col1.remove(4);
        System.out.println(col1);

    }
}
