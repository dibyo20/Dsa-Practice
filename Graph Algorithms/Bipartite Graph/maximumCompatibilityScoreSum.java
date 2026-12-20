public class maximumCompatibilityScoreSum {
    public static int maxSum = 0;

    public static int maxCompatibilitySum(int[][] students, int[][] mentors) {
        int n = students.length;
        backtrack(0, new boolean[n], 0, students, mentors);
        return maxSum;
    }

    public static void backtrack(int studentIndex, boolean[] visited, int currentScore, int[][] students,
            int[][] mentors) {
        if (studentIndex == students.length) {
            maxSum = Math.max(maxSum, currentScore);
            return;
        }

        for (int i = 0; i < mentors.length; i++) {
            if (!visited[i]) {
                visited[i] = true;
                int score = 0;
                for (int j = 0; j < students[studentIndex].length; j++) {
                    if (students[studentIndex][j] == mentors[i][j]) {
                        score++;
                    }
                }
                backtrack(studentIndex + 1, visited, currentScore + score, students, mentors);
                visited[i] = false;
            }
        }
    }

    public static void main(String[] args) {
        int[][] students = { {1, 1, 0}, {1, 0, 1}, {0, 0, 1} };
        int[][] mentors = { {1, 0, 0}, {0, 0, 1}, {1, 1, 0} };
        System.out.println(maxCompatibilitySum(students, mentors));
    }
}
