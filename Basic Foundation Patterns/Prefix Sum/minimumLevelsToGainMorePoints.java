public class minimumLevelsToGainMorePoints {
    public static int minimumLevels(int[] possible) {
        int totalSum = 0;
        for (int i = 0; i < possible.length; i++) {
            if (possible[i] == 0) {
                totalSum--;
            } else {
                totalSum++;
            }
        }

        int alicePrefix = 0;
        for (int i = 0; i < possible.length - 1; i++) {
            if (possible[i] == 0) {
                alicePrefix--;
            } else {
                alicePrefix++;
            }

            if (2 * alicePrefix > totalSum) {
                return i + 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] possible = { 1, 0, 1, 0 };
        System.out.println(minimumLevels(possible));
    }
}
