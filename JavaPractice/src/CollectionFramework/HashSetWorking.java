package CollectionFramework;

import java.util.HashSet;
import java.util.Set;

public class HashSetWorking {

    public static void main(String[] args) {
        //HS  => does not allow duplicate elements
        //    => does not maintain insertion order

        Set<String> set = new HashSet<>();
        set.add("Test");
        set.add("Test");
        System.out.println(set.size());   //
    }
}
