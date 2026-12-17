import java.util.*;

public class findTheDifferenceOfTwoArrays {
    public static List<List<Integer>> findDifference(int[] nums1, int[] nums2) {
        HashSet<Integer> set1 = new HashSet<>();
        HashSet<Integer> set2 = new HashSet<>();
        List<List<Integer>> ans = new ArrayList<>();
        for (int i = 0; i < nums1.length; i++) {
            set1.add(nums1[i]);
        }
        for (int i = 0; i < nums2.length; i++) {
            set2.add(nums2[i]);
        }
        ans.add(new ArrayList<>());
        for (int i : set1) {
            if (!set2.contains(i)) {
                ans.get(0).add(i);
            }
        }
        ans.add(new ArrayList<>());
        for (int i : set2) {
            if (!set1.contains(i)) {
                ans.get(1).add(i);
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        int[] nums1 = { 1, 2, 3 }, nums2 = { 2, 4, 6 };
        System.out.println(findDifference(nums1, nums2));
    }
}
