
import java.util.*;

class Solution {
    public int[][] updateMatrix(int[][] mat) {

        int n = mat.length;
        int m = mat[0].length;

        Queue<pair> q = new LinkedList<>();

        int[][] dir = new int[n][m];
        int[][] vis = new int[n][m];

        // Add all zero cells to the queue
        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){

                if(mat[i][j] == 0){
                    q.add(new pair(i, j, 0));
                    vis[i][j] = 1;
                }
            }
        }

        int[] delRow = {-1, 0, 1, 0};
        int[] delCol = {0, 1, 0, -1};

        // BFS traversal
        while(!q.isEmpty()){

            int r = q.peek().first;
            int c = q.peek().sec;
            int s = q.peek().t;

            q.poll();

            dir[r][c] = s;

            for(int i = 0; i < 4; i++){

                int newR = r + delRow[i];
                int newC = c + delCol[i];

                if(newR >= 0 && newR < n &&
                   newC >= 0 && newC < m &&
                   vis[newR][newC] == 0){

                    vis[newR][newC] = 1;

                    q.add(new pair(newR, newC, s + 1));
                }
            }
        }

        return dir;
    }
}

class pair {
    int first, sec, t;

    public pair(int first, int sec, int t){
        this.first = first;
        this.sec = sec;
        this.t = t;
    }
}