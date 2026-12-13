class Solution {
    public int maxProfit(int[] prices) {
        if (prices == null) {
            throw new IllegalArgumentException("prices must not be null");
        }
        if (prices.length < 2) {
            return 0;
        }
        for (int price : prices) {
            if (price < 0) {
                throw new IllegalArgumentException("prices must be non-negative");
            }
        }
        int profit = 0;
        for (int i = 1; i < prices.length; i++) {
            if (prices[i] > prices[i - 1]) profit += prices[i] - prices[i - 1];
        }
        return profit;
    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        if (solution.maxProfit(new int[]{7, 1, 5, 3, 6, 4}) != 7
                || solution.maxProfit(new int[]{1, 2, 3, 4, 5}) != 4
                || solution.maxProfit(new int[]{7, 6, 4, 3, 1}) != 0
                || solution.maxProfit(new int[0]) != 0) {
            throw new AssertionError("Multi-transaction regression");
        }
        System.out.println("Stock II edge checks passed");
    }
}
