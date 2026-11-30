import java.util.Arrays;

public class checkingExistenceOfEdgeLengthLimitedPaths {
    public static int[] parent;
    public static int[] size;

    public static int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    public static void union(int x, int y) {
        int px = find(x);
        int py = find(y);

        if (px == py) {
            return;
        }

        if (size[px] < size[py]) {
            parent[px] = py;
            size[py] += size[px];
        } else {
            parent[py] = px;
            size[px] += size[py];
        }
    }

    public static boolean[] distanceLimitedPathsExist(int n, int[][] edgeList, int[][] queries) {
        Arrays.sort(edgeList, (a, b) -> Integer.compare(a[2], b[2]));
        parent = new int[n];
        size = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        int[][] sortedQueries = new int[queries.length][4];
        for (int i = 0; i < queries.length; i++) {
            sortedQueries[i][0] = queries[i][0];
            sortedQueries[i][1] = queries[i][1];
            sortedQueries[i][2] = queries[i][2];
            sortedQueries[i][3] = i;
        }
        Arrays.sort(sortedQueries, (a, b) -> Integer.compare(a[2], b[2]));

        boolean[] ans = new boolean[queries.length];
        int edgeIndex = 0;
        for (int i = 0; i < queries.length; i++) {
            int u = sortedQueries[i][0];
            int v = sortedQueries[i][1];
            int limit = sortedQueries[i][2];
            int queryIndex = sortedQueries[i][3];

            while (edgeIndex < edgeList.length && edgeList[edgeIndex][2] < limit) {
                union(edgeList[edgeIndex][0], edgeList[edgeIndex][1]);
                edgeIndex++;
            }
            ans[queryIndex] = find(u) == find(v);
        }
        return ans;
    }

    public static void main(String[] args) {
        int n = 3;
        int edgeList[][] = {{0, 1, 2}, {1, 2, 4}, {2, 0, 8}, {1, 0, 16}};
        int queries[][] = {{0, 1, 2}, {0, 2, 5}};
        boolean[] ans = distanceLimitedPathsExist(n, edgeList, queries);
        for (boolean b : ans) {
            System.out.println(b);
        }
    }
}
