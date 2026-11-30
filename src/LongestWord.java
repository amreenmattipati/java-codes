public class LongestWord {
    public static void main(String[] args) {
        String sentence = "Java programming is fun and challenging";


        String[] words = sentence.split("\\s+");
        String longestWord = "";

        for (String word : words) {

            String cleanWord = word.replaceAll("[^a-zA-Z]", "");

            if (cleanWord.length() > longestWord.length()) {
                longestWord = cleanWord;
            }
        }

        System.out.println("Longest word: " + longestWord + " (Length: " + longestWord.length() + ")");
    }
}
