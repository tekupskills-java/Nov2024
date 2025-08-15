package CollectionFramework;

import java.util.concurrent.ConcurrentHashMap;

public class ConcurrentHMTest {
    public static void main(String[] args) {
        ConcurrentHashMap<String, Integer> concurrentHashMap = new ConcurrentHashMap<>();
        concurrentHashMap.put("Test", 123);
        concurrentHashMap.put("Java", 2341);
        concurrentHashMap.put("Programming", 555);
        concurrentHashMap.put("Language", 8888);

        //HashMap => is thread safe?
        //CHM => Thread safe?
        //in CHM 1 segment = 1 HM
        //CHM = 16
        //16 threads =>


    }
}
