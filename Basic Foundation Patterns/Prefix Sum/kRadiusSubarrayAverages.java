import java.util.*;

public class kRadiusSubarrayAverages {
    public static int[] getAverages(int[] nums, int k) {
        int n = nums.length;
        int[] avgs = new int[n];
        long[] prefixSum = new long[n + 1];
        Arrays.fill(avgs, -1);
        for (int i = 0; i < n; i++) {
            prefixSum[i + 1] = prefixSum[i] + nums[i];
        }

        for (int i = k; i < n - k; i++) {
            long sum = prefixSum[i + k + 1] - prefixSum[i - k];
            avgs[i] = (int) (sum / (2L * k + 1));
        }
        return avgs;
    }

    public static void main(String[] args) {
        int[] nums = { 7, 4, 3, 9, 1, 8, 5, 2, 6 };
        int k = 3;
        System.out.println(Arrays.toString(getAverages(nums, k)));
    }
}
