package CollectionsPractice;

import java.util.*;

public class PairsInList {
    public static void main(String[] args) {
        List<int[]> lst = new ArrayList<>();
        lst.add(new int[]{23,232});
        lst.add(new int[]{4343,342});
        lst.add(new int[]{342234,34563});
        lst.add(new int[]{657,45674});
        lst.sort((a, b) -> Integer.compare(a[1], b[1]));
        for(int[] i:lst) {
            System.out.println(i[0] + "," + i[1]);
        }
    }
}
