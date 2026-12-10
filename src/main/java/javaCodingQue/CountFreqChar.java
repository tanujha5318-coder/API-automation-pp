package javaCodingQue;

import java.util.HashMap;
import java.util.Map;

//  27. Count the Frequency of Each Character in a String (using HashMap)
public class CountFreqChar {
    public static void main(String[] args) {
        // Input string
        String str = "automation";

        // Create HashMap
        HashMap<Character, Integer> map = new HashMap<>();

        // Read each character
        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            // Get existing count or default 0
            int count = map.getOrDefault(ch, 0);

            // Update frequency
            map.put(ch, count + 1);
        }

        // Print frequency of every character
        System.out.println("Character Frequency:");

        for (Map.Entry<Character, Integer> entry
                : map.entrySet()) {

            System.out.println(
                    entry.getKey() + " = " + entry.getValue()
            );
        }

    }
}
