class Solution {

    public List<List<Integer>> res = new ArrayList <>();
    int [][] dir = {{-1, 0}, {1, 0}, {0, 1}, {0, -1}};

    public void bfs(int [][] heights, Queue <int[]> q, boolean[][] visited){
        int m = heights.length;
        int n = heights[0].length;
        while (!q.isEmpty()){
            int[] curr = q.poll();
            int r = curr[0];
            int c = curr[1];
        for (int[] d : dir){
            int nr = r + d[0];
            int nc = c + d[1];
            if (nr >= m || nc >= n || nr < 0 || nc < 0 || visited[nr][nc] == true) 
            continue;

            if (heights[nr][nc] >= heights[r][c]) {
                    visited[nr][nc] = true;
                    q.offer(new int[]{nr, nc});
                }   
        } 
        }
    }

    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        int m = heights.length;
        int n = heights[0].length;

        if(m == 0 || n == 0) return res;

        Queue <int[]> pacQ = new LinkedList<>();
        Queue <int[]> atlQ = new LinkedList<>();

        boolean [][] pacific = new boolean[m][n];
        boolean [][] atlantic = new boolean[m][n];

        for (int i = 0; i < m; i++){
                pacific[i][0] = true; //left
                pacQ.offer(new int[] {i,0});
                atlantic[i][n-1] = true; // right
                atlQ.offer(new int[] {i, n-1});
        }
        for (int i = 0; i < n; i++){
            pacific[0][i] = true; //top
            pacQ.offer(new int[] {0, i});

            atlantic[m-1][i] = true; // bottom
            atlQ.offer(new int[] {m-1, i});
        }
       bfs (heights, pacQ, pacific);
       bfs (heights, atlQ, atlantic);

       for (int i = 0; i < m; i ++)
          for (int j = 0; j < n; j++){
            if (pacific[i][j] && atlantic[i][j])
             res.add(Arrays.asList(i, j));
          }
return res;
    }
}
