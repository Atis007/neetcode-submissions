class Solution {
    public boolean isValidSudoku(char[][] board) {
     Set<Character> seen; 
     for(int i = 0; i < board.length; i++){
        seen = new HashSet<>();
        for(int j = 0; j < board.length; j++){
            if (board[i][j] == '.') {
                continue;
            }

            if(!seen.add(board[i][j])){
                return false;
            }
        }
     }

    for(int j = 0; j < board.length; j++){
        seen = new HashSet<>();
        for(int i = 0; i < board.length; i++){
            if (board[i][j] == '.') {
                continue;
            }

            if(!seen.add(board[i][j])){
                return false;
            }
        }
     }
     
     for(int i = 0; i < board.length; i++){
        seen = new HashSet<>();
        int startRow = (i / 3) * 3;
        int startCol = (i % 3) * 3;
        for(int j = 0; j < board.length; j++){
            if (board[startRow + j / 3][startCol + j % 3] == '.') {
                continue;
            }

            if(!seen.add(board[startRow + j / 3][startCol + j % 3])){
                return false;
            }
        }
     }

     return true;
    }
}
