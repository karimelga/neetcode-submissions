class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> ret = new ArrayList<>();
        Arrays.sort(nums);
        for(int i = 0; i<nums.length; i++){
            int target = -nums[i];
            int j = i+1;
            int k = nums.length-1;
            if(i == 0){
                j = 1;
            }
            if(i == (nums.length-1)){
                k -= 1;
            }
            if(i>0 && nums[i]==nums[i-1]){
                continue;
            }
            while(j<k){
                if(j==i){
                    j++;
                }
                if(k==i){
                    k--;
                }
                if(!(j<k)){
                    break;
                }
                int sum = nums[j]+nums[k];
                if(sum < target){
                    j++;
                }
                else if(sum > target){
                    k--;
                }
                else{
                    List<Integer> list = new ArrayList<>();
                    list.add(nums[i]);
                    list.add(nums[j]);
                    list.add(nums[k]);
                    ret.add(list);
                    j++;
                    k--;
                    while(nums[j]==nums[j-1]){
                        j++;
                        if(!(j<k)){
                            break;
                        }
                    }
                }
            }
        }
        return ret;
    }
}