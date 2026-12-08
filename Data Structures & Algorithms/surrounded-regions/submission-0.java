class Solution {

    private int[][] dir = {{-1,0}, {1, 0}, {0,1}, {0,-1}};

    public void bfs(char[][] board, boolean [][]visited, Queue<int[]> q){
        int m = board.length;
        int n = board[0].length;
while(!q.isEmpty()){
        int[] curr = q.poll();
        int r = curr[0];
        int c = curr[1];
        for (int[] d : dir){
            int nr = r + d[0];
            int nc = c + d[1];
            if(nr < 0 || nc < 0 || nr >= m || nc >= n || visited[nr][nc] == true) 
            continue;

            if(board[nr][nc] == 'O'){
             visited[nr][nc] = true;
            q.offer(new int[] {nr,nc});
        }
}
    }
    }


    public void solve(char[][] board) {
        int m = board.length;
        int n = board[0].length;

        Queue<int[]> q = new LinkedList<>();

        boolean[][] canR = new boolean [m][n];
         for (int i = 0; i < m; i++){
            if(board[i][0] == 'O'){
                 q.offer(new int[] {i, 0});
                 canR[i][0] = true;
            }
            if(board[i][n-1] == 'O') {
                q.offer(new int[] {i, n-1});
                canR[i][n-1] = true;
            }
         }
         for (int i = 0; i < n; i++){
            if(board[0][i] == 'O') {
                q.offer(new int[] {0, i});
                canR[0][i] = true;
            }
            if(board[m-1][i] == 'O') {
                q.offer(new int[] {m-1, i});
                canR[m-1][i] = true;
            }
         }

         bfs(board,canR, q );

         for(int i = 0; i < m; i++)
            for (int j = 0; j < n; j++){
                if (board[i][j] == 'O' && canR[i][j] == false){
                            board[i][j] = 'X';
                }
            }
        
    }
}
