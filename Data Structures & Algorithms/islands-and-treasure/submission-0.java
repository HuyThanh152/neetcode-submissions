class Solution {
    final int inf = 2147483647;
    private static int[][] dfs = {
        {-1, 0}, {1, 0}, {0, 1}, {0, -1}
    };


    public void islandsAndTreasure(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
         
        Queue<int[]> q = new LinkedList<>(); 

        for (int i = 0; i < m; i++)   
           for (int j = 0; j < n; j++){
            if(grid[i][j] == 0)
              q.offer(new int[] {i, j});
           }
    
        while (!q.isEmpty()){
            int[] curr = q.poll();
            int r = curr[0];
            int c = curr[1];

            for (int[] d : dfs){
                int nr = r + d[0];
                int nc = c + d[1];

                if (nr < 0 || nc < 0 || nr >= m || nc >= n || grid[r][c] == -1)
                        continue;
                if (grid[nr][nc] > grid[r][c] + 1) 
                    {
                        grid[nr][nc] = grid[r][c]+1;  
                        q.offer(new int[]{nr, nc});
                        } 
            }



        }
    }
}
