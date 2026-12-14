class Solution {
    public int numEnclaves(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;

        int[][] vis = new int[n][m];

        Queue<pair> q = new LinkedList<>();

        for(int i=0;i<n;i++){
            for(int j =0;j<m;j++){
                if(i==0 || j==0 || i== n-1 || j == m-1){
                    if(grid[i][j]==1){
                        vis[i][j]=1;
                        q.add(new pair(i,j));
                    }
                }
            }
        }
        int[] delRow = {-1,0,1,0};
        int[] delCol = {0,1,0,-1};
        while(!q.isEmpty()){
            int r = q.peek().r;
            int c = q.peek().c;
            q.poll();

            for(int i =0;i<4;i++){
                int nr = r+delRow[i];
                int nc = c+delCol[i];

                if(nr >= 0 && nr < n && nc < m && nc >=0 && vis[nr][nc]==0 && grid[nr][nc]==1){
                    q.add(new pair(nr,nc));
                    vis[nr][nc]=1;
                }
            }

        }
        int cnt = 0;
        for(int i =0;i<n;i++){
            for(int j =0;j<m;j++){
                if(vis[i][j]==0 && grid[i][j]==1){
                    cnt++;
                }
            }
        }
        return cnt;
        
    }
}
class pair{
    int r,c;
    pair(int r, int c){
        this.r= r;
        this.c=c;
    }
}