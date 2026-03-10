package monday;

import java.util.*;

public class WordCount {
    public static void main(String[] args) {
        String[] letters = {"e","e","a","a","b","g","h"};
      
        Map<String, Integer> countMap = new HashMap<>();

        for (String letters1 : letters) {
            countMap.put(letters1, countMap.getOrDefault(letters1, 0) + 1);
        }

        // Print word counts
        for (Map.Entry<String, Integer> entry : countMap.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }
}