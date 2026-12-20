import java.util.*;

public class numberOfWaysToWearDifferentHatsToEachOther {
    public static int numberOfWays(List<List<Integer>> hats) {
        int n = hats.size();
        int MOD = 1_000_000_007;
        @SuppressWarnings("unchecked")
        List<Integer>[] peopleByHat = new ArrayList[41];
        for (int i = 1; i <= 40; i++) {
            peopleByHat[i] = new ArrayList<>();
        }

        for (int person = 0; person < n; person++) {
            for (int hat : hats.get(person)) {
                peopleByHat[hat].add(person);
            }
        }
        int totalMasks = 1 << n;
        int[] dp = new int[totalMasks];
        dp[0] = 1;
        for (int hat = 1; hat <= 40; hat++) {
            int[] next = dp.clone();
            for (int mask = 0; mask < totalMasks; mask++) {
                if (dp[mask] == 0) {
                    continue;
                }
                for (int person : peopleByHat[hat]) {
                    if ((mask & (1 << person)) == 0) {
                        int newMask = mask | (1 << person);
                        next[newMask] = (next[newMask] + dp[mask]) % MOD;
                    }
                }
            }
            dp = next;
        }
        int fullMask = totalMasks - 1;
        return dp[fullMask];
    }

    public static void main(String[] args) {
        List<List<Integer>> hats = new ArrayList<>();
        hats.add(Arrays.asList(3, 4));
        hats.add(Arrays.asList(4, 5));
        hats.add(Arrays.asList(5));
        System.out.println(numberOfWays(hats));
    }
}
