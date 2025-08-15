package Java8;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamIntroProgram {

    public static void main(String[] args) {
        List<Integer> integerList = new ArrayList<>();
        integerList.add(1);
        integerList.add(3);
        integerList.add(5);
        integerList.add(2);
        integerList.add(4);
        integerList.add(9);
        integerList.add(0);

        // add 10 in each element and then do sorting
        List<Integer> list = new ArrayList<>();

        for (int i = 0; i < integerList.size(); i++){
            Integer temp = integerList.get(i);
            list.add(temp + 10);
        }

        Collections.sort(list);
        //inbuilt functional interfaces
        //Function  Predicate Consumer Producer Comparator

       // System.out.println(list);  ///
        //String list 10-20 elements  => which starts with word a (5)   => string length => sort using length

        //source = > integerList
        //one or more intermediate operations = > filter( e ->e > 2).distinct().map(i -> i + 10).sorted()
        //a terminal operation  => collect(Collectors.toList())

        List<Integer> updatedList  = integerList.stream().
                                                filter( e ->e > 2).
                                                distinct().
                                                map(i -> i + 10).
                                                sorted().
                                                collect(Collectors.toList());

        //All operations of a stream are not populated at a time. They are lazily populated as per demand because
        // intermediate operations are not evaluated until terminal operation is invoked.

       // integerList.stream().filter(e -> e >= 0).distinct().map(i -> i + 10).sorted().forEach(System.out::println);

        Stream<Integer>  temp = integerList.stream().filter(e ->e > 2).distinct();

       // System.out.println(integerList);

        List<String> nameList = Arrays.asList("Dinesh", "Ross", "Kagiso", "Steyn", "Sachin", "Dada", "Rahul", "Yuvraj");

        Stream<String> stream = nameList.stream();

        stream.limit(2).forEach(System.out::println); //     //stream consumed here

        /*Stream<String> stream1 = nameList.stream();

        stream1.sorted().distinct().forEach(System.out::println);*/
    }
}
