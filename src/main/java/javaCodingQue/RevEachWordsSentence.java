package javaCodingQue;
//  28. Reverse Each Word in a Sentence
public class RevEachWordsSentence {
    public static void main(String[] args) {
        // Original sentence
        String str = "Java is easy";

        // Split sentence into words
        String[] words = str.split(" ");

        // Store final reversed sentence
        String result = "";

        // Loop through each word
        for (int i = 0; i < words.length; i++) {

            // Get current word
            String word = words[i];

            // Temporary variable for reversed word
            String reverse = "";

            // Reverse current word
            for (int j = word.length() - 1; j >= 0; j--) {

                // Add each character in reverse order
                reverse = reverse + word.charAt(j);
            }

            // Add reversed word to result
            result = result + reverse + " ";
        }

        // Print final output
        System.out.println(result.trim());
    }
}
