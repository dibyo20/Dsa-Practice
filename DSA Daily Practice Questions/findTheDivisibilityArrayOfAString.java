import java.util.*;

public class findTheDivisibilityArrayOfAString {
    public static int[] divisibilityArray(String word, int m) {
        int[] arr = new int[word.length()];
        long r = 0;
        for (int i = 0; i < word.length(); i++) {
            r = (r * 10 + (word.charAt(i) - '0')) % m;
            if (r == 0)
                arr[i] = 1;
            else
                arr[i] = 0;
        }
        return arr;
    }

    public static void main(String[] args) {
        String word = "998244353";
        int m = 3;
        System.out.println(Arrays.toString(divisibilityArray(word, m)));
    }
}
