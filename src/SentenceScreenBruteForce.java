public class SentenceScreenBruteForce {

    public int countSentenceFits(String[] sentence, int rows, int cols) {
        int wordIndex = 0;  // current index in sentence
        int sentenceCount = 0;
        int totalWords = sentence.length;

        for (int i = 0; i < rows; i++) { // outer loop: each row
            int col = 0; // columns used in current row

            for (int j = 0; j < cols; ) { // inner loop: fit words in current row
                String word = sentence[wordIndex];
                int wordLength = word.length();

                // Check if current word fits
                if (j + wordLength <= cols) {
                    j += wordLength; // place word
                    j++; // add space after word (even at end of line)

                    wordIndex++;

                    // if full sentence placed
                    if (wordIndex == totalWords) {
                        sentenceCount++;
                        wordIndex = 0;
                    }
                } else {
                    break; // move to next row if word can't fit
                }
            }
        }

        return sentenceCount;
    }

    public static void main(String[] args) {
        SentenceScreenBruteForce solver = new SentenceScreenBruteForce();

        String[] sentence1 = {"hello", "world"};
        int rows1 = 2, cols1 = 8;
        System.out.println("Output: " + solver.countSentenceFits(sentence1, rows1, cols1)); // Expected: 1

        String[] sentence2 = {"a", "bcd", "e"};
        int rows2 = 3, cols2 = 6;
        System.out.println("Output: " + solver.countSentenceFits(sentence2, rows2, cols2)); // Expected: 2

        String[] sentence3 = {"I", "had", "apple", "pie"};
        int rows3 = 4, cols3 = 5;
        System.out.println("Output: " + solver.countSentenceFits(sentence3, rows3, cols3)); // Expected: 1
    }
}
