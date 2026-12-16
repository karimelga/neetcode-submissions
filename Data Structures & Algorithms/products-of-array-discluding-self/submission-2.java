class Solution {
    
    public int[] productExceptSelf(int[] nums) {
        int prod = 1;
        int num_zero = 0;
        boolean all_zero = false;
        boolean zero_exists = false;
        int index_of_zero = -1;
        int[] ret = new int[nums.length];
        for(int i = 0; i<nums.length; i++){
            if(nums[i] == 0 && num_zero == 0){
                index_of_zero = i;
                num_zero +=1;
                zero_exists = true;
                continue;
            }
            if(num_zero > 1){
                all_zero = true;
                break;
            }
            prod *= nums[i];

        }
        
        
        if(all_zero){
            for(int k = 0; k < nums.length; k++){
                ret[k] = 0;
            }
            return ret;
        }
        else{
            for(int l = 0; l<nums.length; l++){
                if(l == index_of_zero){
                    ret[l] = prod;
                    continue;
                }
                else if(zero_exists){
                    ret[l] = 0;
                }
                else{
                    ret[l] = prod / nums[l];
                }
            }
            return ret;
        }
    }
}  
