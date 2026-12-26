import java.util.*;

public class strangePrinterTwo {
    public static boolean isPrintable(int[][] targetGrid) {
        int m = targetGrid.length;
        int n = targetGrid[0].length;
        boolean[] present = new boolean[61];
        int totalColors = 0;

        int[] minRow = new int[61];
        int[] maxRow = new int[61];
        int[] minCol = new int[61];
        int[] maxCol = new int[61];
        Arrays.fill(minRow, Integer.MAX_VALUE);
        Arrays.fill(minCol, Integer.MAX_VALUE);
        Arrays.fill(maxRow, Integer.MIN_VALUE);
        Arrays.fill(maxCol, Integer.MIN_VALUE);

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                int color = targetGrid[i][j];

                if (!present[color]) {
                    present[color] = true;
                    totalColors++;
                }

                minRow[color] = Math.min(minRow[color], i);
                maxRow[color] = Math.max(maxRow[color], i);
                minCol[color] = Math.min(minCol[color], j);
                maxCol[color] = Math.max(maxCol[color], j);
            }
        }

        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i <= 60; i++) {
            graph.add(new ArrayList<>());
        }

        int[] indegree = new int[61];
        boolean[][] added = new boolean[61][61];
        for (int color = 1; color <= 60; color++) {
            if (!present[color])
                continue;

            for (int i = minRow[color]; i <= maxRow[color]; i++) {
                for (int j = minCol[color]; j <= maxCol[color]; j++) {
                    int otherColor = targetGrid[i][j];
                    if (otherColor != color && !added[color][otherColor]) {
                        graph.get(color).add(otherColor);
                        indegree[otherColor]++;
                        added[color][otherColor] = true;
                    }
                }
            }
        }

        Queue<Integer> q = new LinkedList<>();
        for (int i = 1; i <= 60; i++) {
            if (present[i] && indegree[i] == 0)
                q.offer(i);
        }

        int processedColors = 0;
        while (!q.isEmpty()) {
            int color = q.poll();
            processedColors++;
            for (int neighbor : graph.get(color)) {
                indegree[neighbor]--;
                if (indegree[neighbor] == 0)
                    q.offer(neighbor);
            }
        }
        return processedColors == totalColors;
    }

    public static void main(String[] args) {
        int[][] targetGrid = { { 1, 1, 1, 1 }, { 1, 2, 2, 1 }, { 1, 2, 2, 1 }, { 1, 1, 1, 1 } };
        System.out.println(isPrintable(targetGrid));
    }
}
