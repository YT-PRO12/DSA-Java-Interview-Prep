class Solution {
    public int maxProfit(int[] prices, int fee) {
        if (prices.length == 0) return 0;
        long cash = 0;
        long hold = -prices[0];
        for (int i = 1; i < prices.length; i++) {
            long nextCash = Math.max(cash, hold + prices[i] - fee);
            long nextHold = Math.max(hold, cash - prices[i]);
            cash = nextCash;
            hold = nextHold;
        }
        return (int) cash;
    }
}
