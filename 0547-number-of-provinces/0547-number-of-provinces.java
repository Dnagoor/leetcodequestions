class Solution {
    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        List<List<Integer>> list =new ArrayList<>();

        for(int i= 0 ; i<n ; i++){
            list.add(new ArrayList<>());
        }

        for(int i = 0; i < n; i++){
            for(int j = 0; j<n; j++){
                if(isConnected[i][j]==1 && i != j){
                    list.get(i).add(j);
                }
            }
        }
        int cnt =0;
        int[] vis = new int[n];
        for(int i =0;i<n;i++){
            if(vis[i]==0){
                cnt ++;
                dfs(vis,i,list);
            }
        }
        return cnt;

    }
    void dfs(int[] vis, int n, List<List<Integer>> list){
        vis[n]=1;
        for(Integer i : list.get(n)){
            if(vis[i]==0){
                dfs(vis,i,list);
            }
        }

    }
}