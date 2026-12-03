import java.util.*;

public class parallelCoursesTwo {
    public static int minNumberOfSemesters(int n, int[][] relations, int k) {
        int[] prerequisites = new int[n];
        for (int[] relation : relations) {
            int prev = relation[0] - 1;
            int next = relation[1] - 1;
            prerequisites[next] |= (1 << prev);
        }

        int totalMasks = 1 << n;
        int[] dp = new int[totalMasks];
        Arrays.fill(dp, Integer.MAX_VALUE);
        dp[0] = 0;

        for (int mask = 0; mask < totalMasks; mask++) {
            if (dp[mask] == Integer.MAX_VALUE) {
                continue;
            }
            int available = 0;

            for (int course = 0; course < n; course++) {
                if ((mask & (1 << course)) != 0) {
                    continue;
                }

                if ((prerequisites[course] & mask) == prerequisites[course]) {
                    available |= (1 << course);
                }
            }

            if (available == 0) {
                continue;
            }

            int count = Integer.bitCount(available);
            if (count <= k) {
                int nextMask = mask | available;
                dp[nextMask] = Math.min(dp[nextMask], dp[mask] + 1);
            } else {
                int subset = available;
                while (subset > 0) {
                    if (Integer.bitCount(subset) == k) {
                        int nextMask = mask | subset;
                        dp[nextMask] = Math.min(dp[nextMask], dp[mask] + 1);
                    }
                    subset = (subset - 1) & available;
                }
            }
        }
        return dp[totalMasks - 1];
    }

    public static void main(String[] args) {
        int n = 4;
        int[][] relations = {
                { 2, 1 },
                { 3, 1 },
                { 1, 4 }
        };
        int k = 2;
        System.out.println(minNumberOfSemesters(n, relations, k));
    }

}
