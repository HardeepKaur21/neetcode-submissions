class Solution {
    public int maxProfit(int[] prices) {
        if (prices.length <= 1){
            return 0;
        }

        int buy =0, sell =0, maxProfit = 0;

        while(sell < prices.length){
            if(prices[sell] < prices[buy]){
                buy = sell;
            }

            if(prices[sell] - prices[buy] > maxProfit){
                maxProfit = prices[sell] - prices[buy];
            }

            sell++;
        }

        return maxProfit;
    }
}
