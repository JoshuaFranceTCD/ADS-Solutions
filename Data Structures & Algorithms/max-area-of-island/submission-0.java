class Solution {
    public int maxAreaOfIsland(int[][] grid) {

        int maxArea = 0;
        boolean[][] seen = new boolean[grid.length][grid[0].length];

        for(int r = 0; r < grid.length; r++){
            for(int c = 0; c < grid[0].length; c++){
                if(grid[r][c] ==1 && !seen[r][c]){
                    maxArea = Math.max(maxArea,dfs(r,c,grid,seen));
                }
            }
        }
        return maxArea;
        
    }

    public int dfs(int row, int col, int[][]grid,boolean[][] seen){
        if(row >= grid.length || row < 0 || col >= grid[0].length || col < 0 
            || grid[row][col] == 0 || seen[row][col]) return 0;

        seen[row][col] = true;
        return 1 + dfs(row + 1,col,grid,seen) +  dfs(row - 1,col,grid,seen) + dfs(row,col + 1,grid,seen) + dfs(row,col - 1,grid,seen);
        

    }
}
