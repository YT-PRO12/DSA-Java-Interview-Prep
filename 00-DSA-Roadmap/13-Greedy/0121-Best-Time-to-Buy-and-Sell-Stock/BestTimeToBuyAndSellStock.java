public class BestTimeToBuyAndSellStock {

    public static int maxProfit(int[] prices) {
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

        int minPrice = prices[0];
        int maxProfit = 0;

        for (int i = 1; i < prices.length; i++) {

            if (prices[i] < minPrice) {
                minPrice = prices[i];
            }

            int profit = prices[i] - minPrice;

            maxProfit = Math.max(maxProfit, profit);
        }

        return maxProfit;
    }

    public static void main(String[] args) {

        int[] prices = {7, 1, 5, 3, 6, 4};

        int answer = maxProfit(prices);

        System.out.println("Maximum profit: " + answer);
        if (maxProfit(new int[0]) != 0 || maxProfit(new int[]{5}) != 0
                || maxProfit(new int[]{9, 7, 4, 2}) != 0) {
            throw new AssertionError("Single-transaction boundary regression");
        }
    }
}
