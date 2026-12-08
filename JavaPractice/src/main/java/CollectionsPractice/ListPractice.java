package CollectionsPractice;
import java.util.*;
public class ListPractice {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        list.add(24);
        System.out.println(list);
        list.add(0,11); //index, value to be placed at it
        System.out.println(list);
        System.out.println(list.isEmpty());
        list.clear(); //clears the entire list and delete the elements
        System.out.println(list);
        list.add(12);
        System.out.println(list);
        System.out.println(list.contains(12));
        try {
            System.out.println(list.get(1));
        }
        catch (Exception e) {
            System.out.println(e.getMessage());
        }

    }
}
