import java.util.*;

public class countTripletsThatCanFormTwoArraysOfEqualXOR {
    public static int countTriplets(int[] arr) {
        Map<Integer, Integer> count = new HashMap<>();
        Map<Integer, Integer> sum = new HashMap<>();
        int xor = 0;
        int ans = 0;
        count.put(0, 1);
        sum.put(0, -1);

        for (int k = 0; k < arr.length; k++) {
            xor ^= arr[k];
            int c = count.getOrDefault(xor, 0);
            int s = sum.getOrDefault(xor, 0);

            ans += c * (k - 1) - s;
            count.put(xor, c + 1);
            sum.put(xor, s + k);
        }
        return ans;
    }

    public static void main(String[] args) {
        int[] arr = { 2, 3, 1, 6, 7 };
        System.out.println(countTriplets(arr));
    }
}
