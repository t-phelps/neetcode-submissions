class Solution {
    public int maxProfit(int[] prices) {
        if (prices == null || prices.length < 2) {
            return 0;
        }

        int maxProfit = 0;
        int buy = 0;
        for(int sell = 1; sell < prices.length; sell++) {
            if(prices[sell] < prices[buy]) {
                buy = sell;
            } else {
                maxProfit = Math.max(maxProfit, (prices[sell] - prices[buy]));
            }
        }
        return maxProfit;
    }
}
