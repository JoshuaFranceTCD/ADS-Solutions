class Solution {
    public int orangesRotting(int[][] grid) {

        int ROWS = grid.length, COLS = grid[0].length;

        int nf = 0;

        Queue<int[]> queue = new LinkedList<>();


        for(int r = 0; r < ROWS; r++){
            for(int c = 0; c < COLS; c++){
                if(grid[r][c] == 1) nf++;
                else if(grid[r][c] == 2){
                    queue.offer(new int[]{r,c,0});
                }
            }
        }


        int[][] dirs = {
            {1,0},{-1,0},{0,1},{0,-1}
        };

        int mins = 0;
        while(!queue.isEmpty()){
            int [] pos = queue.poll();
            mins = Math.max(mins,pos[2]);
            int row = pos[0];
            int col = pos[1];
            for(int [] dir : dirs){
                int nr = row + dir[0];
                int nc = col + dir[1];
                if(nr < 0 || nr >= ROWS || nc < 0 
                || nc >= COLS || grid[nr][nc] != 1 ) continue;
                int neighbour = grid[nr][nc];
                grid[nr][nc] = 2;
                nf--;
                queue.offer(new int[]{nr,nc,pos[2] + 1});
            }
        }

        if(nf != 0) return -1;
        return mins;
    }
}
