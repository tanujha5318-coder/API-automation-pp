package javaCodingQue;

import java.util.HashMap;
import java.util.Map;

public class DuplicateCharactersString {
    public static void main(String[] args) {
        // Input string
        String str ="programming";

        // Create HashMap to store character and frequency
        HashMap<Character, Integer> map = new HashMap<>();

        // Loop through every character
        for (int i = 0; i < str.length(); i++) {

            // Get current character
            char ch = str.charAt(i);

            // Get previous count; if absent, use 0
            int count = map.getOrDefault(ch, 0);

            // Increase character count
            map.put(ch, count + 1);
        }

        // Print only duplicate characters
        System.out.println("Duplicate characters:");

        for (Map.Entry<Character, Integer> entry
                : map.entrySet()) {

            // Check if character appears more than once
            if (entry.getValue() > 1) {
                System.out.println(
                        entry.getKey() + " = " + entry.getValue()
                );
            }
        }
    }
}
