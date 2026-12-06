class Solution {
int timeMin = 0;
    
    
    public int orangesRotting(int[][] grid) {
         int m  = grid.length;
        int n = grid[0].length;
         int tmpMin;
         Queue <int[]> q = new LinkedList <>();

    int[][] dir =  {{-1, 0}, {1, 0}, {0, 1}, {0, -1}};
        for (int i = 0; i < m; i++)
           for (int j = 0; j < n; j++){
            if (grid[i][j] == 2){
                   q.offer(new int[] {i, j});
            }
           }

        while (!q.isEmpty()) {
    int size = q.size();
    boolean rotted = false; // Đánh dấu xem lượt này có làm thối thêm quả nào không

    for (int i = 0; i < size; i++) {
        int[] curr = q.poll();
        int r = curr[0];
        int c = curr[1];

        for (int[] d : dir) {
            int nr = r + d[0];
            int nc = c + d[1];

            if (nr >= 0 && nr < m && nc >= 0 && nc < n && grid[nr][nc] == 1) {
                grid[nr][nc] = 2;
                q.offer(new int[]{nr, nc});
                rotted = true; // Có ít nhất 1 quả bị thối thêm trong phút này
            }
        }
    }

    // Chỉ tăng phút khi thực sự có quả cam mới bị thối
    if (rotted) {
        timeMin++;
    }
}
for (int i = 0; i < m; i++)
           for (int j = 0; j < n; j++){
            if (grid[i][j] == 1){
                 return -1;
            }
           }

           return timeMin;
    }
}
