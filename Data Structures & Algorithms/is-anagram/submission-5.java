class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()){
            return false;
        }

        TreeMap<Character, Integer> karim = new TreeMap<>();
        TreeMap<Character, Integer> joel = new TreeMap<>();

        for (int i = 0; i < s.length(); i++){
            if (!karim.containsKey(s.charAt(i))){
                karim.put(s.charAt(i), 1);
            }
            else{
                karim.put(s.charAt(i), karim.get(s.charAt(i)) + 1);
            }
        }

        for (int i = 0; i < t.length(); i++){
            if (!joel.containsKey(t.charAt(i))){
                joel.put(t.charAt(i), 1);
            }
            else{
                joel.put(t.charAt(i), joel.get(t.charAt(i)) + 1);
            }
        }

        ArrayList<Character> jason = new ArrayList<>(karim.keySet());
        ArrayList<Character> at = new ArrayList<>(joel.keySet());


        for (int i = 0; i < jason.size(); i++){
            if (!jason.get(i).equals( at.get(i))){
                return false;
            }
            if (!karim.get(jason.get(i)).equals(joel.get(at.get(i)))){
                return false;
            }
        }

        return true;

        

        
    }
}

