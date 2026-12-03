import java.util.*;

public class bagOfTokens {
    public static int bagOfTokensScore(int[] tokens, int power) {
        int left = 0;
        int right = tokens.length - 1;
        int score = 0;
        int maxScore = 0;
        Arrays.sort(tokens);
        while (left <= right) {
            if (power >= tokens[left]) {
                power -= tokens[left];
                score++;
                left++;
                maxScore = Math.max(maxScore, score);
            } else if (score > 0) {
                score--;
                power += tokens[right];
                right--;
            } else {
                break;
            }
        }
        return maxScore;
    }

    public static void main(String[] args) {
        int[] tokens = { 100, 200, 300, 400 };
        int power = 200;
        System.out.println(bagOfTokensScore(tokens, power));
    }
}
