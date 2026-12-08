import java.util.HashMap;

public class minimumNumberOfOperationsToMakeArrayEmpty {
    public static int minOperations(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        int minOp = 0;
        for (int freq : map.values()) {
            if (freq == 1) {
                return -1;
            }
            minOp += (freq + 2) / 3;
        }
        return minOp;
    }

    public static void main(String[] args) {
        int[] nums = { 2, 3, 3, 2, 2, 4, 2, 3, 4 };
        System.out.println(minOperations(nums));
    }
}
