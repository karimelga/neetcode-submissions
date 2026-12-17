class Solution {
    public boolean isValidSudoku(char[][] board) {
    boolean dup = false;
    for(int r = 0; r < 9; r++){
        for(int c = 0; c < 9; c++){
            char current_char = board[r][c];
            if(current_char == '.'){
                continue;
            }
            //check row
            for(int i = 0; i<9; i++){
                if(i==c){
                    continue;
                }
                else{
                    if(board[r][i] == current_char){
                        return false;
                    }
                    continue;
                }
            }
            //check column
            for(int j = 0; j<9; j++){
                if(j==r){
                    continue;
                }
                else{
                    if(board[j][c] == current_char){
                        return false;
                    }
                    continue;
                }
            }

            //check cube
            if(r<3 && c<3){
                for(int i = 0; i<3; i++){
                    for(int j = 0; j<3;j++){
                        if((i==r) && (j==c)){
                            continue;
                        }
                        if(current_char == board[i][j]){
                            return false;
                        }
                    }
                }
            }
            else if(r<3 && c<6){
                for(int i = 0; i<3; i++){
                    for(int j = 3; j<6; j++){
                        if((i==r) && (j==c)){
                            continue;
                        }
                        if(current_char == board[i][j]){
                            return false;
                        }
                    }
                }
            }
            else if(r<3 && c<9){
                for(int i = 0; i<3; i++){
                    for(int j = 6; j<9 ;j++){
                        if((i==r) && (j==c)){
                            continue;
                        }
                        if(current_char == board[i][j]){
                            return false;
                        }
                    }
                }
            }
            else if(r<6 && c<3){
                for(int i = 3; i<6; i++){
                    for(int j = 0; j<3 ;j++){
                        if((i==r) && (j==c)){
                            continue;
                        }
                        if(current_char == board[i][j]){
                            return false;
                        }
                    }
                }
            }
            else if(r<6 && c<6){
                for(int i = 3; i<6; i++){
                    for(int j = 3; j<6 ;j++){
                        if((i==r) && (j==c)){
                            continue;
                        }
                        if(current_char == board[i][j]){
                            return false;
                        }
                    }
                }
            }
            else if(r<6 && c<9){
                for(int i = 3; i<6; i++){
                    for(int j = 6; j<9 ;j++){
                        if((i==r) && (j==c)){
                            continue;
                        }
                        if(current_char == board[i][j]){
                            return false;
                        }
                    }
                }
            }
            else if(r<9 && c<3){
                for(int i = 6; i<9; i++){
                    for(int j = 0; j<3 ;j++){
                        if((i==r) && (j==c)){
                            continue;
                        }
                        if(current_char == board[i][j]){
                            return false;
                        }
                    }
                }
            }
            else if(r<9 && c<6){
                for(int i = 6; i<9; i++){
                    for(int j = 3; j<6; j++){
                        if((i==r) && (j==c)){
                            continue;
                        }
                        if(current_char == board[i][j]){
                            return false;
                        }
                    }
                }
            }
            else if(r<9 && c<9){
                for(int i = 6; i<9; i++){
                    for(int j = 6; j<9 ;j++){
                        if((i==r) && (j==c)){
                            continue;
                        }
                        if(current_char == board[i][j]){
                            return false;
                        }
                    }
                }
            }

            
        }
    }
    return true;
        


    }
}

