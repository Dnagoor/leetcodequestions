import java.util.*;

class pair {
    int f;
    int s;

    pair(int f, int s) {
        this.f = f;
        this.s = s;
    }
}

class Solution {
    public int numIslands(char[][] grid) {

        int n = grid.length;
        int m = grid[0].length;

        int[][] vis = new int[n][m];
        int cnt = 0;

        // Find the triggering '1'
        for (int row = 0; row < n; row++) {
            for (int col = 0; col < m; col++) {

                if (vis[row][col] == 0 && grid[row][col] == '1') {
                    cnt++;
                    bfs(row, col, vis, grid);
                }
            }
        }

        return cnt;
    }

    public void bfs(int row, int col, int[][] vis, char[][] grid) {

        int n = grid.length;
        int m = grid[0].length;

        vis[row][col] = 1;

        Queue<pair> q = new LinkedList<>();
        q.add(new pair(row, col));

        int[] delR = {-1, 1, 0, 0};
        int[] delC = {0, 0, -1, 1};

        while (!q.isEmpty()) {

            int r = q.peek().f;
            int c = q.peek().s;

            q.poll();

            for (int i = 0; i < 4; i++) {

                int new_r = r + delR[i];
                int new_c = c + delC[i];

                if (new_r >= 0 && new_r < n &&
                    new_c >= 0 && new_c < m &&
                    vis[new_r][new_c] == 0 &&
                    grid[new_r][new_c] == '1') {

                    vis[new_r][new_c] = 1;
                    q.add(new pair(new_r, new_c));
                }
            }
        }
    }
}