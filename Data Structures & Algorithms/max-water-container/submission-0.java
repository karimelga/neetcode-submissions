class Solution {
    public int maxArea(int[] heights) {
        if(heights.length==2){
            int max = Math.min(heights[0],heights[1]);
            return max;
        }
        int max = 0; 
        int left = 0;
        int right = heights.length - 1;
        while(left < right){
            int area = Math.min(heights[left], heights[right]) * Math.abs(left-right);
            max = Math.max(max, area);
            if(heights[left]>heights[right]){
                right--;
            }
            else{
                left++;
            }
        }
        return max;
    }
}
