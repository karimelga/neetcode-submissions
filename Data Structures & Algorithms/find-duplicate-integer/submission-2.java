class Solution {
    public int findDuplicate(int[] nums) {
        HashSet<Integer> wanted_list = new HashSet<>();
        for(int i = 0; i < nums.length; i++){
            if(wanted_list.contains(nums[i])){
                return nums[i];
            }
            else{
                wanted_list.add(nums[i]);
            }
        }
        return 1;
    }
}
