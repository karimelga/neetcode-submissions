class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
            List<List<String>> array = new ArrayList<>();
            if(strs.length == 0){
                return array;
            }
            if(strs.length == 1){
                List<String> word = new ArrayList<>();
                word.add(strs[0]);
                array.add(word);
                return array;
            }
            Map<Map<Character, Integer>, ArrayList<String>> master = new HashMap<>();
            for(int i = 0; i < strs.length; i++){
                Map<Character, Integer> ID = new HashMap<>();
                for(int k = 0; k<strs[i].length(); k++){
                    char c = strs[i].charAt(k);
                    if(ID.containsKey(c)){
                        int temp = ID.get(c);
                        temp += 1;
                        ID.put(c,temp);
                    }
                    else{
                        ID.put(c,1);
                    }
                }
                if(master.containsKey(ID)){
                    ArrayList<String> list = master.get(ID);
                    list.add(strs[i]);
                    master.put(ID, list);
                }
                else{
                    ArrayList<String> list = new ArrayList<>();
                    list.add(strs[i]);
                    master.put(ID, list);
                }
            }
            array.addAll(master.values());
            return array;
    }
}
