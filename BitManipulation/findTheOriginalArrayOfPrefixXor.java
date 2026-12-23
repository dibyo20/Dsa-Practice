import java.util.*;

public class findTheOriginalArrayOfPrefixXor {
    public static int[] findArray(int[] pref) {
        int n = pref.length;
        int[] ans = new int[n];
        ans[0] = pref[0];
        for (int i = 1; i < n; i++) {
            ans[i] = pref[i - 1] ^ pref[i];
        }
        return ans;
    }

    public static void main(String[] args) {
        int[] pref = { 5, 2, 0, 3, 1 };
        System.out.println(Arrays.toString(findArray(pref)));
    }
}
