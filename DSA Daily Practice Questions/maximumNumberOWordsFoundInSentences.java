public class maximumNumberOWordsFoundInSentences {
    public static int mostWordsFound(String[] sentences) {
        int maxWords = 0;
        for (int i = 0; i < sentences.length; i++) {
            String[] words = sentences[i].split(" ");
            maxWords = Math.max(maxWords, words.length);
        }
        return maxWords;
    }

    public static void main(String[] args) {
        String[] sentences = { "alice and bob love leetcode", "i think so too", "this is great thanks very much" };
        System.out.println(mostWordsFound(sentences));
    }
}
