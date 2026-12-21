public class minimumOperationsToMakeTheArrayIncreasing {
    public static int minOperations(int[] nums) {
        int n = nums.length;
        int ans = 0;
        int diff = 0;
        for (int i = 1; i < n; i++) {
            if (nums[i] <= nums[i - 1]) {
                diff = nums[i - 1] - nums[i] + 1;
                ans += diff;
                nums[i] += diff;
            } else if (nums[i] == nums[i - 1]) {
                ans += 1;
                nums[i] += 1;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        int[] nums = { 1, 5, 2, 4, 1 };
        System.out.println(minOperations(nums));
    }
}
