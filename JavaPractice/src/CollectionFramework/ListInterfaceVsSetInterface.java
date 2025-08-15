package CollectionFramework;

import java.util.*;

public class ListInterfaceVsSetInterface {

    public static void main(String[] args) {
        List<String> list = new LinkedList<>();
        list.add("4321");  //Node1
        list.add("9999");
        list.add("2323");
        list.add("4321");
        list.add("9999");
        list.add("2323");
        list.add("4321");
        list.add("9999");
        list.add("2323");
        list.add("4321");
        list.add("9999");
        list.add("2323"); //Node12
        //System.out.println("Size of list = "+list.size());  //
        System.out.println("Print List elements "+list); //Test1 Test Test2

        Set<String> set = new HashSet<>();
        set.add("4321");
        set.add("9999");
        set.add("2323");
       // System.out.println("Size of set = "+set.size());  //
        System.out.println("Print Set elements "+set); //

        //int array
        //10 size
        //5 index = 100;
        //remove element from an array at the index 5
        //arrayName[5] = null;  =>
    }
}
