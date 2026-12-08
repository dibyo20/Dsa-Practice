import java.util.HashMap;

public class minimumRoundsToCompleteAllTasks {
    public static int minimumRounds(int[] tasks) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int task : tasks) {
            map.put(task, map.getOrDefault(task, 0) + 1);
        }

        int minRounds = 0;
        for (int freq : map.values()) {
            if (freq == 1) {
                return -1;
            }
            minRounds += (freq + 2) / 3;
        }
        return minRounds;
    }

    public static void main(String[] args) {
        int[] tasks = { 2, 2, 3, 3, 2, 4, 4, 4, 4, 4 };
        System.out.println(minimumRounds(tasks));
    }
}
