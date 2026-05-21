class Solution {
    public int maxProfit(int[] prices) {
        int min = Integer.MAX_VALUE , right = 0 , currentProfit = 0, maxProfit=Integer.MIN_VALUE;

        while( right < prices.length){
            min = Math.min(min, prices[right]);
            currentProfit = prices[right] - min;
            maxProfit = Math.max(currentProfit,maxProfit);
            right++;
        }
        return maxProfit;
    }
}
