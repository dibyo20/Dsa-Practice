import java.util.*;

public class largestColorValueInADirectedGraph {
    public static int largestPathValue(String colors, int[][] edges) {
        int n = colors.length();
        int[] indegree = new int[n];
        List<List<Integer>> graph = new ArrayList<>();
        int[][] dp = new int[n][26];
        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }

        for (int[] edge : edges) {
            indegree[edge[1]]++;
            graph.get(edge[0]).add(edge[1]);
        }

        Queue<Integer> q = new LinkedList<>();
        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0) {
                q.add(i);
            }
        }

        int proccessed = 0;
        int ans = 0;
        while (!q.isEmpty()) {
            int node = q.poll();
            proccessed++;
            int currentColor = colors.charAt(node) - 'a';
            dp[node][currentColor]++;
            ans = Math.max(ans, dp[node][currentColor]);

            for (int child : graph.get(node)) {
                for (int c = 0; c < 26; c++) {
                    dp[child][c] = Math.max(dp[child][c], dp[node][c]);
                }
                indegree[child]--;
                if (indegree[child] == 0) {
                    q.add(child);
                }
            }
        }
        return proccessed == n ? ans : -1;
    }

    public static void main(String[] args) {
        String colors = "abaca";
        int[][] edges = { { 0, 1 }, { 0, 2 }, { 2, 3 }, { 3, 4 } };
        System.out.println(largestPathValue(colors, edges));
    }
}
