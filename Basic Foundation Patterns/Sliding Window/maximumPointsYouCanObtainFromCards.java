public class maximumPointsYouCanObtainFromCards {
    public static int maxScore(int[] cardPoints, int k) {
        int n = cardPoints.length;
        int totalSum = 0;
        for (int i = 0; i < n; i++) {
            totalSum += cardPoints[i];
        }

        if (k == n) {
            return totalSum;
        }

        int maxSum = 0;
        int left = 0;
        int right = n - k;
        int currentSum = 0;
        for (int i = left; i < right; i++) {
            currentSum += cardPoints[i];
        }

        maxSum = totalSum - currentSum;
        while (right < n) {
            currentSum += cardPoints[right];
            currentSum -= cardPoints[left];
            int score = totalSum - currentSum;
            maxSum = Math.max(maxSum, score);
            left++;
            right++;
        }
        return maxSum;
    }

    public static void main(String[] args) {
        int[] cardPoints = { 1, 2, 3, 4, 5, 6, 1 };
        int k = 3;
        System.out.println(maxScore(cardPoints, k));
    }
}
