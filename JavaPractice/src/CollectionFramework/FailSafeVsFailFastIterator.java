package CollectionFramework;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class FailSafeVsFailFastIterator {

    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        list.add("Test1");
        list.add("Test2");
        list.add("Test3");
        list.add("Test4");
        list.add("Test5");
        list.add("Test6");

        /*for(String s : list){
            //During iteration process I am going to modify the collection
            System.out.println("Get elements from List "+s);
            //list.remove("Test6"); fail fast
        }*/

        Iterator<String> iterator = list.iterator();
        while (iterator.hasNext()){
            System.out.println("Get elements from List "+iterator.next());
            iterator.remove();   //fail safe
        }
    }
}
