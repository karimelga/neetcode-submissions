class Solution {

    public String encode(List<String> strs) {
        if (strs.size()==0){
            String ret = "字";
            return ret;
        }
        else if(strs.size() == 1){
            String ret = 'π' + strs.get(0);
            return ret;
        }
        else{
            String ret = "";
            char limiter = '€';
            for (int i = 0; i < strs.size()-1; i++){
                ret += strs.get(i);
                ret += limiter;
            }
            ret += strs.get(strs.size()-1);
            System.out.print(ret);
            return ret;
        }
    }

    public List<String> decode(String str) {
        char c1 = str.charAt(0);
        if (str.equals("字")){
            List<String> ret = new ArrayList<>();
            return ret;
        }
        else if(c1 == 'π'){
            List<String> ret = new ArrayList<>();
            String retu = "";
            for(int i = 1; i < str.length(); i ++){
                retu += str.charAt(i);
            }
            ret.add(retu);
            return ret;
        }
        else{
        List<String> result = new ArrayList<>();
        String word = "";
        for(int i = 0; i < str.length(); i++){
            char c = str.charAt(i);
            if(c == '€'){
                result.add(word);
                word = "";
                continue;
            }
            word += c;
        }
        result.add(word);
        return result;
        }
    }
}
