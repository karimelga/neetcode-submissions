class Solution {
    public int maxProfit(int[] prices) {
        int right = 0;
        int left = 0;
        int max = 0;

        while(right < prices.length){
            max = Math.max(max, prices[right] - prices[left]);
            if(prices[right]-prices[left] < 0) left = right;
            right++;
        }

        while(left < prices.length){
            max = Math.max(max, prices[prices.length-1] - prices[left]);
            left++;
        } 

        return max;     

    }
}
