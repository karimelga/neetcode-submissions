class Solution {
    public boolean isPalindrome(String s) {
        String only_alphabet_s;
        int original_size = s.length();
        StringBuilder sb = new StringBuilder(s.length());
        for (int i = 0; i < s.length(); i ++){
            char c = s.charAt(i);
            
            if( ((c>=65) && (c<=90)) || ((c>=97) && (c<=122)) || Character.isDigit(c)){
                sb.append(c);
            }
        }
        only_alphabet_s = sb.toString();
        only_alphabet_s = only_alphabet_s.toLowerCase();
        s = only_alphabet_s;
        StringBuilder tb = new StringBuilder(original_size);
        String reverse_s;
        tb.append(s);
        reverse_s = tb.reverse().toString();
        System.out.println(reverse_s);
        for (int i = 0; i < reverse_s.length(); i++){
            if(s.charAt(i)!=reverse_s.charAt(i)){
                return false;
            }
        }
        return true;
    }
}
