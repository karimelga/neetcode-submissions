class Solution {
    public int longestConsecutive(int[] nums) {
        if(nums.length == 0){
            return 0;
        }
        else if(nums.length == 1){
            return 1;
        }
            else{
            //add everything to hashset
            HashSet<Integer> nums_set = new HashSet<>();
            HashSet<Integer> wanted_list = new HashSet<>();
            for(int i = 0; i < nums.length; i++){
                nums_set.add(nums[i]);
            }
            //
            ArrayList<Integer> len_of_seqs = new ArrayList<>();
            for(int i = 0; i < nums.length; i++){
                if(nums_set.contains(nums[i]-1)){
                    continue;
                }
                else if(nums_set.contains(nums[i]+1)){
                    int target = nums[i];
                    int count = 1;
                    if(wanted_list.contains(target)){
                        continue;
                    }
                    wanted_list.add(target);
                    while(nums_set.contains(target+1)){
                         count++;
                         target++;
                    }
                    len_of_seqs.add(count);
                }
                else{
                    len_of_seqs.add(1);
                }
            }
            //find max
            int max = 0;
            for(int i = 0; i<len_of_seqs.size();i++){
                if(i==0){
                    max = len_of_seqs.get(i);
                }
                else if(max<len_of_seqs.get(i)){
                    max = len_of_seqs.get(i);
                }
            }
            return max;

            }
    }
}
