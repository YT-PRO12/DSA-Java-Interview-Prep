import java.util.Random;
class RegressionTest {
    public static void main(String[] args) {
        Solution s = new Solution();
        assert s.maxProfit(new int[]{7,1,5,3,6,4}) == 7;
        assert s.maxProfit(new int[]{1,2,3,4,5}) == 4;
        assert s.maxProfit(new int[]{7,6,4,3,1}) == 0;
        assert s.maxProfit(new int[]{2,2,2}) == 0;
        Random r = new Random(122);
        for (int trial = 0; trial < 1000; trial++) {
            int[] p = new int[1 + r.nextInt(9)];
            for (int i = 0; i < p.length; i++) p[i] = r.nextInt(21);
            assert s.maxProfit(p) == brute(p);
        }
    }
    private static int brute(int[] prices) {
        int cash = 0, hold = Integer.MIN_VALUE / 4;
        for (int price : prices) {
            int oldCash = cash;
            cash = Math.max(cash, hold + price);
            hold = Math.max(hold, oldCash - price);
        }
        return cash;
    }
}
