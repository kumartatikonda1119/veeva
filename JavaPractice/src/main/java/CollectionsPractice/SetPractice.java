package CollectionsPractice;

import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

public class SetPractice {
    public static void main(String[] args) {
        Set<String> set = new TreeSet<>();
        System.out.println(set.isEmpty());
        set.add("kumar");
        set.add("kumar");
        set.add("vishnu");
//        System.out.println(set);
//        set.remove("kumar");
//        System.out.println(set);
        System.out.println(set.contains("vishnu"));
        set.clear();
        System.out.println(set);
    }
}
