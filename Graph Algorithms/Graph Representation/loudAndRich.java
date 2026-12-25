import java.util.*;

public class loudAndRich {
    public static int[] ans;
    public static List<List<Integer>> graph;

    public static int[] landr(int[][] richer, int[] quiet) {
        int n = quiet.length;
        ans = new int[n];
        Arrays.fill(ans, -1);

        graph = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }

        for (int[] edge : richer) {
            graph.get(edge[1]).add(edge[0]);
        }

        for (int i = 0; i < n; i++) {
            dfs(i, quiet);
        }
        return ans;
    }

    public static int dfs(int x, int[] quiet) {
        if (ans[x] != -1)
            return ans[x];
        ans[x] = x;
        for (int i : graph.get(x)) {
            int temp = dfs(i, quiet);
            if (quiet[temp] < quiet[ans[x]])
                ans[x] = temp;
        }
        return ans[x];
    }

    public static void main(String[] args) {
        int[][] richer = { { 1, 0 }, { 2, 1 }, { 3, 1 }, { 3, 7 }, { 4, 3 }, { 5, 3 }, { 6, 3 } };
        int[] quiet = { 3, 2, 5, 4, 6, 1, 7, 0 };
        System.out.println(Arrays.toString(landr(richer, quiet)));
    }
}
