package javaCodingQue;

import java.util.HashMap;

public class FirstNonRepeatedchar {
    public static void main(String[] args) {
        // Input string
        String str = "swiss";

        // Store character frequency
        HashMap<Character, Integer> map = new HashMap<>();

        // Step 1: Count every character
        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            // Increase character frequency
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        // Step 2: Find first non-repeated character
        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            // Check if character occurs only once
            if (map.get(ch) == 1) {

                System.out.println(
                        "First non-repeated character: " + ch
                );

                // Stop after finding first character
                break;
            }
        }
    }
}
