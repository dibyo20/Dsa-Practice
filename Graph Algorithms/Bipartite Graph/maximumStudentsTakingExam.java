import java.util.*;

public class maximumStudentsTakingExam {
    public static int maxStudents(char[][] seats) {
        int m = seats.length;
        int n = seats[0].length;
        int[][] dp = new int[m][1 << n];
        for (int[] row : dp) {
            Arrays.fill(row, Integer.MIN_VALUE);
        }

        for (int row = 0; row < m; row++) {
            List<Integer> validMasks = getValidMasks(seats[row]);
            for (int currentMask : validMasks) {
                int currentCount = Integer.bitCount(currentMask);

                if (row == 0) {
                    dp[row][currentMask] = currentCount;
                    continue;
                }

                List<Integer> previousMasks = getValidMasks(seats[row - 1]);

                for (int previousMask : previousMasks) {
                    boolean leftDiagonal = (currentMask & (previousMask << 1)) == 0;
                    boolean rightDiagonal = (currentMask & (previousMask >> 1)) == 0;
                    if (leftDiagonal && rightDiagonal) {
                        dp[row][currentMask] = Math.max(dp[row][currentMask], dp[row - 1][previousMask] + currentCount);
                    }
                }
            }
        }

        int answer = 0;
        for (int mask = 0; mask < (1 << n); mask++) {
            answer = Math.max(answer, dp[m - 1][mask]);
        }
        return answer;
    }

    public static List<Integer> getValidMasks(char[] seats) {
        int n = seats.length;
        List<Integer> validMasks = new ArrayList<>();
        for (int mask = 0; mask < (1 << n); mask++) {
            if ((mask & (mask << 1)) != 0) {
                continue;
            }

            boolean valid = true;
            for (int col = 0; col < n; col++) {
                if ((mask & (1 << col)) != 0 && seats[col] == '#') {
                    valid = false;
                    break;
                }
            }

            if (valid) {
                validMasks.add(mask);
            }
        }
        return validMasks;
    }

    public static void main(String[] args) {
        char[][] seats = {
                { '#', '.', '#', '#', '.', '#' },
                { '.', '#', '#', '#', '#', '.' },
                { '#', '.', '#', '#', '.', '#' }
        };
        System.out.println(maxStudents(seats));
    }
}
