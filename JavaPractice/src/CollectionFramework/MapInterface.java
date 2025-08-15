package CollectionFramework;

import java.util.*;

public class MapInterface {

    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        list.add("Test");

        //Set<Integer> set = new HashSet<>();
        //

        Map<String, Integer> map = new HashMap<>();
        map.put("456", 85695);   //456 => generate hashCode() =>  unique int value => indexFor() method => returns index in table[]
        map.put("678", 85695);
        map.put("123", 8888);  //8888
        map.put("345", 8565);

        System.out.println(map.get("123"));   //pass Key => generate hashCode() => pass hashCode to indexFor() => returns index in table[]
        //map.keySet();  //returns all keys in Map    ==> 456  678  123  345
        //map.entrySet(); //returns key-value pairs present in Map   => 456-85695   678-85695  123-8888 345-8565
        //map.values(); //returns all values     => 85695 85695 8888 8565

        //System.out.println(map);


        /*
        System.out.println(map.get(null));  //8888
        map.put(null, 9999);  //9999
        System.out.println(map.get("123"));  //9999     null   => want to provide default value for a key

        System.out.println(map.size());  //1*/


        //When we want to store values in Key/Value format we use Map interface
        //Map does not allow duplicates Keys => it will replace older Value with new Value
        //In HashMap we can store 1 Null as Key
        //We can store duplicate Values in Map
        //In Map, we don't maintain insertion order

        //put()   => storing
        //get()   => retrieval/to get value



    }

    void test(){
        Map<String, Integer> map = new HashMap<>();   //Thread safe  =>
        map.put("456", 85695);   //456 => generate hashCode() =>  unique int value => indexFor() method => returns index in table[]
        map.put("678", 85695);
        map.put("123", 8888);  //8888
        map.put("345", 8565);
    }
}
