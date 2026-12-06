import java.util.*;

public class successfulPairsOfSpellsAndPotions {
    public static int[] successfulPairs(int[] spells, int[] potions, long success) {
        int n = spells.length;
        int m = potions.length;
        int[] ans = new int[n];
        Arrays.sort(potions);
        for (int i = 0; i < n; i++) {
            int spell = spells[i];
            int start = 0;
            int end = m - 1;
            int mid = 0;
            long requiredPotion = (success + spell - 1) / spell;
            while (start <= end) {
                mid = start + (end - start) / 2;
                if (potions[mid] >= requiredPotion) {
                    end = mid - 1;
                } else {
                    start = mid + 1;
                }
            }
            ans[i] = m - start;
        }
        return ans;
    }

    public static void main(String[] args) {
        int[] spells = {5, 1, 3};
        int[] potions = {1, 2, 3, 4, 5};
        long success = 7;
        int[] ans = successfulPairs(spells, potions, success);
        System.out.println(Arrays.toString(ans));
    }
}
