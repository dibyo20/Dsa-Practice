import java.util.*;

public class maximumEmployeesToBeInvitedToAMeeting {
    public static int maximumInvitations(int[] favorite) {
        int n = favorite.length;
        int[] indegree = new int[n];
        int[] depth = new int[n];
        Arrays.fill(depth, 1);

        for (int i = 0; i < n; i++) {
            indegree[favorite[i]]++;
        }

        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        while (!queue.isEmpty()) {
            int node = queue.poll();
            int next = favorite[node];
            depth[next] = Math.max(depth[next], depth[node] + 1);

            indegree[next]--;
            if (indegree[next] == 0) {
                queue.offer(next);
            }
        }

        boolean[] visited = new boolean[n];
        int twoCycleSum = 0;
        int maxCycle = 0;
        for (int i = 0; i < n; i++) {
            if (indegree[i] > 0 && !visited[i]) {
                int current = i;
                int cycleLength = 0;

                while (!visited[current]) {
                    visited[current] = true;
                    cycleLength++;
                    current = favorite[current];
                }

                if (cycleLength == 2) {
                    int a = i;
                    int b = favorite[i];
                    twoCycleSum += depth[a] + depth[b];
                } else {
                    maxCycle = Math.max(maxCycle, cycleLength);
                }
            }
        }
        return Math.max(twoCycleSum, maxCycle);
    }

    public static void main(String[] args) {
        int favorite[] = {2, 2, 1, 2};
        System.out.println(maximumInvitations(favorite));
    }
}
