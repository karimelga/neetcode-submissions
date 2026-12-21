class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int i = 0;
        int k = numbers.length-1;
        int[] list = new int[2];

        while(i<k){
            int sum = numbers[i] + numbers[k];
            if(sum < target){
                i++;
            }
            else if(sum > target){
                k--;
            }
            else{
                list[0] = i+1;
                list[1] = k+1;
                break;
            }
        }
        return list;
    }
}
