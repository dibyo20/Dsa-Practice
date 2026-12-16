public class calculateMoneyInLeetcodeBank {
    public static int totalMoney(int n) {
        int weeks = n / 7;
        int remainingDays = n % 7;
        int sum = (7 * weeks * (weeks + 7)) / 2;
        for (int i = 0; i < remainingDays; i++) {
            sum += (weeks + 1) + i;
        }
        return sum;
    }

    public static void main(String[] args) {
        int n = 20;
        System.out.println(totalMoney(n));
    }
}
