class Solution {
    public int minStepsToTarget(int[][] grid, int[] target) {
       int m = grid.length;
        int n = grid[0].length;
        int dist[][] = new int[m][n];
        for(int row[]:dist)
            Arrays.fill(row, -1);
        Queue<int[]> q = new LinkedList<>();
        int dr[] = {-1, 0, 1, 0};
        int dc[] = {0, 1, 0, -1};
        int bit[] = {1, 2, 4, 8};

        for(int r = 0; r<m; r++){
            for(int c = 0; c<n;c++){
                if(r==0 && (grid[r][c] & 1)!=0 || c==n-1 && (grid[r][c] &2)!=0 || r == m-1 && (grid[r][c] &4)!=0 || c==0 && (grid[r][c] & 8)!=0 ){
                    dist[r][c] = 1;
                    q.offer(new int[]{r, c});
                }
            }
        }

        while(!q.isEmpty()){
            int curr[] = q.poll();
            int r = curr[0];
            int c = curr[1];
            if(r == target[0] && c == target[1])
                return dist[r][c];
            for(int d = 0; d<4; d++){
                int nr = r+dr[d];
                int nc = c+dc[d];
                if(nr >= 0 && nr<m && nc>=0 && nc<n && dist[nr][nc] == -1 && (grid[r][c] & bit[d]) != 0){
                    dist[nr][nc] = dist[r][c] +1;
                    q.offer(new int[]{nr, nc});
                }
            }
        }
        return -1;
    }
}