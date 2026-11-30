public class circularArrayLoop {
    public static int nextIndex(int[] nums, int curr) {
        int n = nums.length;
        return ((curr + nums[curr]) % n + n) % n;
    }

    public static boolean isValid(int[] nums, int curr, boolean direction) {
        if (nums[curr] > 0 != direction) {
            return false;
        }
        return nextIndex(nums, curr) != curr;
    }

    public static boolean circularLoop(int[] nums) {
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            boolean direction = nums[i] > 0;
            int slow = i;
            int fast = i;

            while (true) {
                if (!isValid(nums, slow, direction))
                    break;

                slow = nextIndex(nums, slow);

                if (!isValid(nums, fast, direction))
                    break;

                fast = nextIndex(nums, fast);

                if (!isValid(nums, fast, direction))
                    break;

                fast = nextIndex(nums, fast);

                if (slow == fast)
                    return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        int[] nums = { 2, -1, 1, 2, 2 };
        System.out.println(circularLoop(nums));
    }
}
