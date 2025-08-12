package com.coding.patterns;

import java.util.*;
import java.util.stream.Collectors;

public class DynamicSortMapJava8 {
    public static void main(String[] args) {
    	// Original map
    	Map<String, String> hm = new HashMap<>();
        hm.put("67487N", "NREG");
        hm.put("67848N", "TFSA");
        hm.put("67485S", "RRSP");

        // Sort by the numeric part of the key in descending order
        Map<String, String> sortedMap = hm.entrySet()
            .stream()
            .sorted((entry1, entry2) -> {
                String key1 = entry1.getKey();
                String key2 = entry2.getKey();

                // Extract numeric part of the keys
                int num1 = Integer.parseInt(key1.replaceAll("\\D+", ""));
                int num2 = Integer.parseInt(key2.replaceAll("\\D+", ""));

                // Sort by numeric value in descending order
                return Integer.compare(num2, num1);
            })
            .collect(Collectors.toMap(
                Map.Entry::getKey,
                Map.Entry::getValue,
                (e1, e2) -> e1,
                LinkedHashMap::new // Maintain the sorted order
            ));

        // Print the sorted map
        sortedMap.forEach((key, value) -> 
            System.out.println("Key: " + key + ", Value: " + value)
        );
    }
}
