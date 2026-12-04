public class mergeTripletsToFormTargetTriplet {
    public static boolean mergeTriplets(int[][] triplets, int[] target) {
        boolean first = false;
        boolean second = false;
        boolean third = false;

        for (int[] triplet : triplets) {
            if (triplet[0] > target[0] || triplet[1] > target[1] || triplet[2] > target[2]) {
                continue;
            }

            if (triplet[0] == target[0])
                first = true;
            if (triplet[1] == target[1])
                second = true;
            if (triplet[2] == target[2])
                third = true;
        }
        return first && second && third;
    }

    public static void main(String[] args) {
        int[][] triplets = { { 2, 5, 3 }, { 1, 8, 4 }, { 1, 7, 5 } };
        int[] target = { 2, 7, 5 };
        System.out.println(mergeTriplets(triplets, target));
    }
}
