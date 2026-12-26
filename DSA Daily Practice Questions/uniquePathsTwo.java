public class uniquePathsTwo {
    public static int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int m = obstacleGrid.length;
        int n = obstacleGrid[0].length;
        int[][] dp = new int[m][n];

        int ans = solve(obstacleGrid, 0, 0, dp);
        return ans;
    }

    public static int solve(int[][] obstacleGrid, int i, int j, int[][] dp) {
        int m = obstacleGrid.length;
        int n = obstacleGrid[0].length;

        if (i >= m || j >= n || obstacleGrid[i][j] == 1) {
            return 0;
        }

        if (i == m - 1 && j == n - 1) {
            return 1;
        }

        if (dp[i][j] != 0) {
            return dp[i][j];
        }

        int right = solve(obstacleGrid, i, j + 1, dp);
        int down = solve(obstacleGrid, i + 1, j, dp);

        dp[i][j] = right + down;
        return dp[i][j];
    }

    public static void main(String[] args) {
        int[][] obstacleGrid = { { 0, 0, 0 }, { 0, 1, 0 }, { 0, 0, 0 } };
        System.out.println(uniquePathsWithObstacles(obstacleGrid));
    }
}
