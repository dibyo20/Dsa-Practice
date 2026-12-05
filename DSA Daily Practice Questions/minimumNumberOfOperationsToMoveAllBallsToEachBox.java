public class minimumNumberOfOperationsToMoveAllBallsToEachBox {
    public static int[] minOperations(String boxes) {
        int[] ans = new int[boxes.length()];
        int leftBalls = 0;
        int rightBalls = 0;
        for (int i = 0; i < boxes.length(); i++) {
            if (boxes.charAt(i) == '1') {
                ans[0] += i * 1;
                rightBalls++;
            }
        }

        for (int i = 0; i < boxes.length() - 1; i++) {
            if (boxes.charAt(i) == '1') {
                leftBalls++;
                rightBalls--;
            }
            ans[i + 1] = ans[i] + leftBalls - rightBalls;
        }
        return ans;
    }

    public static void main(String[] args) {
        String boxes = "001011";
        int[] ans = minOperations(boxes);
        for (int i = 0; i < ans.length; i++) {
            System.out.print(ans[i] + " ");
        }
    }
}