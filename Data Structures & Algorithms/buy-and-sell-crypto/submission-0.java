class Solution {
    public int maxProfit(int[] prices) {
        int lowest = prices[0];
        int max = 0;
        for (int i = 1; i < prices.length; i++) {
            int today = prices[i];
            if (today - lowest > max) {
                max = today - lowest;
            }
            if (today < lowest) {
                lowest = today;
            }
        }
        return max;
    }
}
