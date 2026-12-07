public class countSubarraysWithScoreLessThanK {
    public static long countSubarrays(int[] arr, long k) {
        long count = 0;
        long sum = 0;
        int left = 0;
        for (int right = 0; right < arr.length; right++) {
            sum += arr[right];
            while (sum * (right - left + 1) >= k) {
                sum -= arr[left];
                left++;
            }
            count += right - left + 1;
        }
        return count;
    }

    public static void main(String[] args) {
        int[] arr = { 2, 1, 4, 3, 5 };
        int k = 10;
        System.out.println(countSubarrays(arr, k));
    }
}
