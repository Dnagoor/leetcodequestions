class Solution {
    public int orangesRotting(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int cntFresh=0;
        Queue<pair> q = new LinkedList<>();

        int[][] vis = new int[n][m];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(vis[i][j]==0 && grid[i][j]==2){
                    q.add(new pair(i,j,0));
                    vis[i][j]=1;
                }
                else {if(grid[i][j]==1) cntFresh++;}
            }
        }
        int[] dirRow = {-1,0,1,0};
        int[] dirCol= {0,-1,0,1};
        int maxTime= 0;
        int cnt=0;
        while(!q.isEmpty()){
            int r = q.peek().f;
            int c = q.peek().s;
            int tm= q.peek().t;
            maxTime = Math.max(maxTime,tm);
            q.poll();

            for(int i =0;i<4;i++){
                int nr = r + dirRow[i];
                int nc = c + dirCol[i];

                if(nr < n && nr>=0 && nc < m && nc >=0 && vis[nr][nc]==0 && grid[nr][nc]==1){
                    vis[nr][nc]=1;
                    q.add(new pair(nr,nc,tm+1));
                    cnt++;// find the number of fresh converted into rotten
                }
            }

        }
        if(cntFresh != cnt) return -1;
        return maxTime;
        
    }
}
class pair{
    int f,s,t;
    public pair(int f , int s , int t){
        this.f=f;
        this.s=s;
        this.t=t;
    }
}