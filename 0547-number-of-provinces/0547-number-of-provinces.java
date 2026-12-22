class Solution {
    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;

        boolean [] visited = new boolean[n];

        int provinces = 0;

        for(int i=0; i<n; i++){
            if(!visited[i]){
                dfs(i, visited, isConnected);

                provinces++;
            }
        }

        return provinces;
    }

    public static void dfs(int current, boolean [] visited, int[][] isConnected){

        visited[current] = true;
        for(int next =0; next<isConnected.length; next++){
            
            if(!visited[next] && isConnected[current][next] == 1){
                dfs(next, visited, isConnected);
            }
        }
    }
}