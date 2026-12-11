class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        if(nums.length == 1){
            return nums;
        }
        Map<Integer, Integer> master = new HashMap<>();
        ArrayList<Integer> ret_array_list = new ArrayList<>();
        for(int num : nums){
            master.put(num, master.getOrDefault(num, 0)+1);
        }
        int max = 0;
        int high_num;
        for(int i = 0; i < k; i++){
            max = 0;
            high_num = 0;
            for(int num : nums){
                if((master.containsKey(num)) && (master.get(num)>max)){
                    max = master.get(num);
                    high_num = num;
                }
            }
            ret_array_list.add(high_num);
            master.remove(high_num);
        }
        int[] ret_array = new int[ret_array_list.size()];
        for(int l = 0; l < ret_array_list.size(); l++){
            ret_array[l] = ret_array_list.get(l);
        }
        return ret_array;
    }
}
