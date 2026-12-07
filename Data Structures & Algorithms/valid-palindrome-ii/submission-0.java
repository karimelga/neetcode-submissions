class Solution {
    public boolean validPalindrome(String s) {
        int length = s.length();
        char last_char = s.charAt(length-1);

        if (last_char == '!'){
            length -= 1;
        }
        if(last_char == '.'){
            length -=1;
        }
        if(last_char == '?'){
            length -= 1;
        }


        char[] char_to_remove = new char[length];
        for (int i = 0; i < length; i++){
                char_to_remove[i] = s.charAt(i);
        }
        int l = 0;
        for(l = 0; l < char_to_remove.length; l++){
            if(char_to_remove[l] == ' '){
                continue;
            }
            boolean palindrome = true;
            for(int i = 0, j = length-1; i < j; i++, j--){ //CHECK IF ITs a palindrome
                while(s.charAt(i) == ' '){
                    i++;
                }
                while(s.charAt(j)==' '){
                    j--;
                }
                if(i>=j){
                    palindrome = true;
                    return true;
                }
                if (i == l){
                    i++;
                }
                if (j == l){
                    j--;
                }

                if (s.charAt(i) != s.charAt(j)){
                    palindrome = false;
                    break;
                }
    }
                if (palindrome == true){
                    return true;
                    }          
}
                return false;

}
}
