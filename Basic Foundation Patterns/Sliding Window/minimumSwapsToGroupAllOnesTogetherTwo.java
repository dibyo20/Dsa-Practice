public class minimumSwapsToGroupAllOnesTogetherTwo {
    public static int minSwaps(int[] nums) {
        int n = nums.length;
        int totalOnes = 0;
        for (int num : nums) {
            if (num == 1)
                totalOnes++;
        }

        if (totalOnes <= 1)
            return 0;

        int currentOnes = 0;
        for (int i = 0; i < totalOnes; i++) {
            currentOnes += nums[i];
        }

        int maxOnes = currentOnes;
        for (int i = 1; i < n; i++) {
            currentOnes -= nums[(i - 1) % n];
            currentOnes += nums[(i + totalOnes - 1) % n];
            maxOnes = Math.max(maxOnes, currentOnes);
        }
        return totalOnes - maxOnes;
    }

    public static void main(String[] args) {
        int[] nums = { 0, 1, 0, 1, 1, 0, 0 };
        System.out.println(minSwaps(nums));
    }
}
