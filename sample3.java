package monday;
import java.util.*;

public class sample3 {
    public static void main(String[] args) {
        int[] arr = {5, 2, 3, 5, 1, 2, 4};

        Set<Integer> unique = new LinkedHashSet<>();
        Set<Integer> duplicates = new LinkedHashSet<>();

        for (int num : arr) {
            if (!unique.add(num)) {  // add() returns false if element already exists
                duplicates.add(num);
            }
        }

        System.out.println("Duplicate elements: " + duplicates);
    }
}