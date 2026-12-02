class Solution {

    int maxS = 0;
   
     private int dfs(int[][] grid, int i, int j){
         int n = grid[0].length;
        int m = grid.length;

        if(i < 0 || j < 0 || j >= n || i >= m || grid[i][j] == 0){
            return 0;
        }
        else  {
            grid[i][j] = 0;
            return 1+ dfs(grid, i+1, j) +
        dfs(grid, i-1, j)+
        dfs(grid, i, j+1 )+
        dfs(grid, i, j-1 );
        }
        
        

    }
    public int maxAreaOfIsland(int[][] grid) {
        int n = grid[0].length;
        int m = grid.length;
        
        for (int i = 0; i < m; i++)
           for(int j = 0; j < n; j++){
            if (grid[i][j] == 1 ){
                int tmpMax = dfs(grid, i, j);
                maxS = Math.max(maxS, tmpMax);   
            }
           }
           return maxS;
    }
}
