import java.util.*;

public class divideArrayInSetsOfKConsecutiveNumbers {
    public static boolean isPossibleDivide(int[] nums, int k) {
        if (nums.length % k != 0) {
            return false;
        }
        TreeMap<Integer, Integer> map = new TreeMap<>();
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        while (!map.isEmpty()) {
            int start = map.firstKey();
            for (int i = start; i < start + k; i++) {
                if (!map.containsKey(i)) {
                    return false;
                }
                map.put(i, map.get(i) - 1);
                if (map.get(i) == 0) {
                    map.remove(i);
                }
            }
        }
        return true;
    }

    public static void main(String[] args) {
        int[] nums = { 1, 2, 3, 3, 4, 4, 5, 6 };
        int k = 4;
        System.out.println(isPossibleDivide(nums, k));
    }
}
