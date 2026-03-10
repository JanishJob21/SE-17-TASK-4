package monday;

import java.util.*;

public class FirstUnique {
    public static void main(String[] args) {
        int[] arr = {4, 5, 1, 2, 0, 4, 1, 2, 3};

        // LinkedHashMap preserves the insertion order
        Map<Integer, Integer> countMap = new LinkedHashMap<>();

        // Count occurrences of each number
        for (int num : arr) {
            countMap.put(num, countMap.getOrDefault(num, 0) + 1);
        }

        // Find the first number with count 1
        for (Map.Entry<Integer, Integer> entry : countMap.entrySet()) {
            if (entry.getValue() == 1) {
                System.out.println("First unique element: " + entry.getKey());
                break;  // stop after finding the first unique element
            }
        }
    }
}