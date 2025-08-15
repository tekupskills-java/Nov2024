package CollectionFramework;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class LoopsInCollection {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        list.add("Test1");
        list.add("Test2");
        list.add("Test3");
        list.add("Test4");
        list.add("Test5");
        list.add("Test6");

        //loop iteration
        //for loop
        //for each enhanced for loop

        /*for(int  i = 0; i < list.size(); i++){
            System.out.println("Get elements from List "+list.get(i));
        }

        System.out.println("===========");

        //for each
        for (String s : list){
            System.out.println("Get elements from List "+s);
        }

        */

        /*List<Integer> integerList = new ArrayList<>();
        integerList.add(1);
        integerList.add(2);
        integerList.add(3);
        integerList.add(4);
        integerList.add(5);

        for(Integer integer : integerList){
            System.out.println("Get elements from List "+integer);
        }
        */

        List<Integer> integerList = new ArrayList<>();
        integerList.add(1);
        integerList.add(2);
        integerList.add(3);
        integerList.add(4);
        integerList.add(5);

        Iterator<Integer> iterator = integerList.iterator();
        while (iterator.hasNext()){
            System.out.println("Get elements from List "+iterator.next());
        }

        //Fail Safe iterators vs Fail Fast iterators
        //external iterators vs internal iterators
        //fail safe vs fail fast collections  =>
        //Collections class methods


    }
}
