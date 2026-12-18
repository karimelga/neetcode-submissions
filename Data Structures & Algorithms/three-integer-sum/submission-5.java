class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> ret = new ArrayList<>();
        Arrays.sort(nums);
        for(int i = 0; i < nums.length; i++){
                int target = -nums[i];
                int j = i+1;
                if(i == 0){
                    j = 1;
                }
                int k = nums.length-1;
                if(i == nums.length-1){
                    k = i - 1;
                }
                if(i>0 && nums[i]==nums[i-1]){
                    continue;
                }

                while(j<k){
                    int cur_sum = nums[j] + nums[k];
                    
                    if(cur_sum<target){
                        j++;
                        continue;
                    }
                    else if(cur_sum>target){
                        k--;
                        continue;
                    }
                    else{
                        List<Integer> list = new ArrayList<>();
                        list.add(nums[j]);
                        list.add(nums[k]);
                        list.add(nums[i]);
                        ret.add(list);
                        j++;
                        k--;
                        while (j < k && nums[j] == nums[j - 1]) {
                            j++;
                        }
                    }
                }
            
        }
        return ret;

    }
}
