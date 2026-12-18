class Solution {
    public boolean isValidSudoku(char[][] board) {
        //better solution
        //check row
        for(int r = 0; r<9; r++){
            HashSet<Character> seen = new HashSet<>();
            for(int i = 0; i<9;i++){
                char current = board[r][i];
                if(current == '.'){
                    continue;
                }
                if(seen.contains(current)){
                    return false;
                }
                else{
                    seen.add(current);
                }
            }
        }
        //check columns
        for(int c = 0; c<9; c++){
            HashSet<Character> seen = new HashSet<>();
            for(int i = 0; i<9;i++){
                char current = board[i][c];
                if(current == '.'){
                    continue;
                }
                if(seen.contains(current)){
                    return false;
                }
                else{
                    seen.add(current);
                }
            }
        }
        //check cubes
        for(int r = 0; r<9; r+=3){
            for(int c = 0; c<9; c=c+3){
                HashSet<Character> seen = new HashSet<>();
                int inner_count = 0;
                int outer_count = 0;        
                for(int l = r; outer_count<3; outer_count++,l++,inner_count=0){
                    for(int j = c; inner_count < 3; inner_count++,j++){
                        char current = board[l][j];
                        if(current == '.'){
                            continue;
                        }
                        if(seen.contains(current)){
                            return false;
                        }
                        else{
                            seen.add(current);
                        }
                    }
                }
        }
    }
    return true;

}
}
