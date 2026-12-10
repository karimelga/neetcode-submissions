class Solution {

class word_node{
    String word;
    Map<Character, Integer> ID = new HashMap<>();
    word_node next = null;
    word_node prev = null;
    boolean checked = false;
}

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
    // will reference the master_hashmap when grouping
    Map<Map<Character, Integer>, List<String>> master_hashmap = new HashMap<>();
    //created linked list of words and give each word finger print
    word_node newNode = new word_node();
    word_node head = newNode;
    head.prev = null;
    word_node current = head;
    head.word = strs[0];
    Map<Character, Integer> id = new HashMap<>();
    for(int k = 0; k < strs[0].length(); k++){
            char c = strs[0].charAt(k);
            if(id.containsKey(c)){
                int current_value = id.get(c);
                current_value += 1;
                id.put(c, current_value);
                }
                else{
                    id.put(c, 1);
                }
            }
                head.ID = id;
    for(int i = 1; i < strs.length;i++){
            current.next = new word_node();
            word_node prev = current;
            current = current.next;
            current.prev = prev;
            current.word = strs[i];
            id = new HashMap<>();
            for(int j = 0; j < strs[i].length(); j++){
                char c = strs[i].charAt(j);
                if(id.containsKey(c)){
                    int current_value = id.get(c);
                    current_value += 1;
                    id.put(c, current_value);
                }
                else{
                    id.put(c, 1);
                }
            }
            current.ID = id; 
        
    }
    //we have a doublly linked list of words
    word_node start = head;

    while(start.next != null){
        if(master_hashmap.containsKey(start.ID)){
            List<String> temp = master_hashmap.get(start.ID);
            temp.add(start.word);
            master_hashmap.put(start.ID, temp);
        }
        else{
            List<String> group = new ArrayList<>();
            group.add(start.word);
            master_hashmap.put(start.ID, group);
        }
        start = start.next;
    }
        if(master_hashmap.containsKey(start.ID)){
            List<String> temp = master_hashmap.get(start.ID);
            temp.add(start.word);
            master_hashmap.put(start.ID, temp);
        }
        else{
            List<String> group = new ArrayList<>();
            group.add(start.word);
            master_hashmap.put(start.ID, group);
        }
        start = head;
        int iteration = 0;
        while(start.next!= null){
            if(master_hashmap.containsKey(start.ID)){
                array.add(master_hashmap.get(start.ID));
                master_hashmap.remove(start.ID);
                start = start.next;
            }
            else{
                start = start.next;
            }
        }
        if(master_hashmap.containsKey(start.ID)){
                array.add(master_hashmap.get(start.ID));
                master_hashmap.remove(start.ID);
                start = start.next;
            }
            return array;

    }
} 
