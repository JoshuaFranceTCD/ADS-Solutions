class Solution {
    public boolean isValidSudoku(char[][] board) {
        int ROWS = board.length;
        int COLS = board[0].length;

        // check rows
        for(int r = 0; r < ROWS; r++){
            HashSet<Character> row = new HashSet<>();
            for(int c = 0; c < COLS; c++){
                char n = board[r][c];
                if (n == '.') continue;
                if(n < '1' || n > '9' || row.contains(n)) return false;
                row.add(n);
            }
        }

        // check columns
        for(int c = 0; c < COLS; c++){
            HashSet<Character> col = new HashSet<>();
            for(int r = 0; r < ROWS; r++){
                char n = board[r][c];
                if (n == '.') continue;
                if(n < '1' || n > '9' || col.contains(n)) return false;
                col.add(n);
            }
        }

        // check 4x4

        for(int rowBlock = 0; rowBlock < 9; rowBlock+=3){
            for(int colBlock = 0; colBlock < 9; colBlock+=3){
                HashSet<Character> block = new HashSet<>();
                for(int r = 0; r < 3; r++){
                    for(int c = 0; c < 3; c++){
                        char n = board[r + rowBlock][c + colBlock];
                        if (n == '.') continue;

                        if(n < '1' || n > '9' || block.contains(n)) return false;
                        block.add(n);
                    }
                }
            }   
        }

        return true;
    }
}
