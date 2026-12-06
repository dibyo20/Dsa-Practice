import java.util.*;

public class mostProfitAssigningWork {
    public static class Job {
        int difficulty;
        int profit;

        Job(int difficulty, int profit) {
            this.difficulty = difficulty;
            this.profit = profit;
        }
    }

    public static int maxProfitAssignment(int[] difficulty, int[] profit, int[] worker) {
        Job[] jobs = new Job[difficulty.length];
        for (int i = 0; i < difficulty.length; i++) {
            jobs[i] = new Job(difficulty[i], profit[i]);
        }
        Arrays.sort(jobs, (a, b) -> Integer.compare(a.difficulty, b.difficulty));

        int[] maxPrefix = new int[difficulty.length];
        maxPrefix[0] = jobs[0].profit;
        for (int i = 1; i < difficulty.length; i++) {
            maxPrefix[i] = Math.max(maxPrefix[i - 1], jobs[i].profit);
        }

        int maxProfit = 0;
        for (int ability : worker) {
            int low = 0;
            int high = jobs.length - 1;
            int bestIndex = -1;

            while (low <= high) {
                int mid = low + (high - low) / 2;

                if (jobs[mid].difficulty <= ability) {
                    bestIndex = mid;
                    low = mid + 1;
                } else {
                    high = mid - 1;
                }
            }

            if (bestIndex != -1) {
                maxProfit += maxPrefix[bestIndex];
            }
        }
        return maxProfit;
    }

    public static void main(String[] args) {
        int[] difficulty = { 2, 4, 6, 8, 10 };
        int[] profit = { 10, 20, 30, 40, 50 };
        int[] worker = { 4, 5, 6, 7 };
        System.out.println(maxProfitAssignment(difficulty, profit, worker));
    }
}
