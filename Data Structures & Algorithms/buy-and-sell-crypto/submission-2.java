class Solution {
    public int maxProfit(int[] prices) {
        int left = 0;
        int right = 0;
        int best = 0;

        while(right < prices.length) {

            if(prices[right] < prices[left]) {
                left = right;
            } else if (prices[right] > prices[left]){
                int sum = prices[right] - prices[left];
                best = Math.max(best, sum);
            } 
            right++;

        }

        return best;

    }
}
