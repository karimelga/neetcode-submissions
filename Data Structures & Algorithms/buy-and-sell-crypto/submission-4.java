class Solution {
    public int maxProfit(int[] prices) {
        if(prices.length==1){
            return 0;
        }
        int max = 0;
        int right = 1;
        int left = 0;
        while(right < prices.length){
            if(prices[left]>prices[right] && right!=prices.length-1){
                left = right;
                right = left+1;
            }
            
            max = Math.max(max, prices[right] - prices[left]);
            right++;
        }
        return max;

    }
}
