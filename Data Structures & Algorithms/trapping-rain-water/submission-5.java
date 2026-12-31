class Solution {
    public int trap(int[] height) {
        if(height.length == 1){
            return 0;
        }
        int left_final_index = 0;
        int right_final_index = height.length - 1;
        boolean final_ = false;
        ArrayList<ArrayList<Integer>> waters_list = new ArrayList<>();
        for(int i = 0; i<height.length-1; i++){
            if(height[i]!=0){
                int left = height[i];
                int count = 1;
                ArrayList<Integer> waters = new ArrayList<>();
                while(true){
                    int water = left - height[i+count];
                    if(water<=0){
                        i +=count - 1;
                        waters_list.add(waters);
                        break;
                    }
                    else if((i+count)==height.length-1){
                        left_final_index = i;
                        final_ = true;
                        break;
                    }
                    else{
                        waters.add(water);
                        count++;
                    }
                }
            }
            if(final_){
                break;
            }
        }
        if(final_){
        for(int i = right_final_index;i>left_final_index+1;i--){
            int left = height[i];
            int count = 1;
            ArrayList<Integer> waters = new ArrayList<>();
                while(true){
                    int water = left - height[i-count];
                    if(water<=0){
                        i -=(count - 1);
                        waters_list.add(waters);
                        break;
                    }
                    else if((i-count)==left_final_index){
                        left_final_index = i;
                        final_ = true;
                        break;
                    }
                    else{
                        waters.add(water);
                        count++;
                    }
                }
        }
        }
        

    
        int sum = 0;
        for(int i = 0; i < waters_list.size(); i++){
            for(int j = 0; j<waters_list.get(i).size();j++){
                sum+=waters_list.get(i).get(j);
            }
        }
        return sum;
    }
}

