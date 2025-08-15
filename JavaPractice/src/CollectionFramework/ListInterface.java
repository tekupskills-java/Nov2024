package CollectionFramework;

import sun.awt.image.ImageWatched;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class ListInterface {
    //Coding to interface
    public static void main(String[] args) {

        List list = new ArrayList<>();
        list.add(100);
        list.add("Test");
        list.add(true);
        list.add("Java");
        list.add("TestJava");

        //add _123 after each record
        //for loop
        //Custom objects

        //Generics  => compile time type check
        List<String> stringList = new ArrayList<>();
        stringList.add("Test");
        stringList.add("Java");
       // stringList.add(123);

        System.out.println(list);

        List<String> list1 = new LinkedList<>();
        list1.add("Test");
        // stringList.add(123);

    }
}
