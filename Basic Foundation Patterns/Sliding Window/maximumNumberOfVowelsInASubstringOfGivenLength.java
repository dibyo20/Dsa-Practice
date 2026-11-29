public class maximumNumberOfVowelsInASubstringOfGivenLength {
    public static int maxVowels(String s, int k) {
        int maxCount = 0;
        int count = 0;
        int left = 0;
        int right = 0;
        while (right < s.length()) {
            if (isVowel(s.charAt(right))) {
                count++;
            }
            if (right - left + 1 == k) {
                maxCount = Math.max(maxCount, count);
                if (isVowel(s.charAt(left))) {
                    count--;
                }
                left++;
            }
            right++;

            if (maxCount == k) {
                return k;
            }
        }
        return maxCount;
    }

    public static boolean isVowel(char c) {
        return c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u';
    }

    public static void main(String[] args) {
        System.out.println(maxVowels("abciiidef", 3));
    }
}
