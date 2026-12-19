public class applyOperationsToMakeAllArrayElementsEqualToZero {
    public static boolean checkArray(int[] nums, int k) {
        int n = nums.length;
        int[] diff = new int[n + 1];
        int activeOperations = 0;
        for (int i = 0; i < n; i++) {
            activeOperations += diff[i];
            int effective = nums[i] - activeOperations;

            if (effective < 0) {
                return false;
            }

            if (i + k > n && effective > 0) {
                return false;
            }

            if (effective > 0) {
                activeOperations += effective;
                diff[i + k] -= effective;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        int[] nums = { 2, 2, 3, 1, 1, 0 };
        int k = 3;
        System.out.println(checkArray(nums, k));
    }
}
