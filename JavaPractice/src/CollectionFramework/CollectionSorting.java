package CollectionFramework;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CollectionSorting {
    public static void main(String[] args) {
        List<Integer> integerList = new ArrayList<>();
        integerList.add(1);
        integerList.add(3);
        integerList.add(5);
        integerList.add(2);
        integerList.add(4);
        integerList.add(9);
        integerList.add(0);

        //sort for loop
        System.out.println(integerList);

        Collections.sort(integerList);

        System.out.println(integerList);
        //util Utility folder => classes => static methods
        //methods
        //Comparable and Comparator

        List<String> list = new ArrayList<>();  //
        list.add("6666");
        list.add("2222");
        list.add("9999");
        list.add("90900");
        list.add("1212");
        list.add("3333");
        list.add("8787");
        list.add("32323");
        list.add("90900");

        //sort for loop
        System.out.println(list); //

        Collections.sort(list);

        System.out.println(list);    //


    }
}
