package monday;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.logging.Logger;

public class sample {
    private static final Logger l1 = Logger.getLogger(sample.class.getName());

    public static void main(String[] args) {
        List<String> l = new ArrayList();  // Correct generic declaration
        l.add("HI"); 
        l.add("HI"); 
        
      System.out.println(l);// Duplicate will be ignored by HashSet
        l1.info("Set contents: " + l.toString());  // Convert set to string
    }
}