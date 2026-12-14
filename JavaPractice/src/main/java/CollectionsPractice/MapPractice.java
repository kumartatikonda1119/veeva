package CollectionsPractice;

import java.util.HashMap;
import java.util.Map;

public class MapPractice {
    public static void main(String[] args) {
        Map<Integer, Integer> map = new HashMap<>();
        map.put(1, 2);
        map.put(2, 3);
        map.put(3, 1);
        map.put(4, 4);
        for(var i:map.entrySet()){
            System.out.println(i.getKey());
            System.out.println(i.getValue());
        }
    }
}
