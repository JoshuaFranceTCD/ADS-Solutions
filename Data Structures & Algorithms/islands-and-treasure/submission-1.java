class Solution {
    public void islandsAndTreasure(int[][] grid) {
        int ROWS = grid.length;
        int COLS = grid[0].length;


        // Efficient solution. MultiSource bfs from each treasure to the traversablel area.

        Queue<int[]> q = new LinkedList<>();

        for(int r = 0; r < ROWS; r++){
            for(int c = 0; c < COLS; c++){
                if(grid[r][c] == 0){
                   q.offer(new int[]{r,c});
                }
            }
        }
        //boolean [][] seen = new boolean [ROWS][COLS];
        int[][] dirs = { {1,0},{-1,0},{0,1},{0,-1}};


        while(!q.isEmpty()){
            int[] coord = q.poll();
            int row = coord[0];
            int col = coord[1];

            for(int [] dir : dirs){
                int newRow = row + dir[0], newCol = col + dir[1];
                if(newRow >= 0 && newRow < ROWS && newCol >= 0 && newCol < COLS && grid[newRow][newCol] == Integer.MAX_VALUE){
                    q.offer(new int[]{newRow,newCol});
                    grid[newRow][newCol] = grid[row][col] + 1;
                }
            }
            /*
            if(row + 1 < ROWS && grid[row+1][col] == Integer.MAX_VALUE){
                grid[row+1][col] == grid[row][col] + 1;
                q.offer(new int[]{row +1,col});
            }
            */
        }


        
    }
}
