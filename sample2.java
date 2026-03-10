package monday;
import java.util.*;

public class sample2 {
    public static void main(String[] args) {
        Set<Integer> l = new LinkedHashSet<Integer>();  // Corrected syntax
        int[] arr = {5, 2, 3, 5, 1, 2, 4};

        for(int i = 0; i < arr.length; i++) {
            l.add(arr[i]);  // HashSet will ignore duplicates automatically
        }

        System.out.println("Unique elements in the set: " + l);
    }
}