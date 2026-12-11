class Solution {
    List<Integer> ans = new ArrayList<>();
    int V;

    private boolean dfs(int node  , List<List<Integer>> adj , boolean[] vis , boolean[] path , boolean[] safe){
        vis[node] = path[node] = true;
        safe[node] = false;
            for( int it : adj.get(node)){
                if(!vis[it]){
                    if(dfs(it , adj , vis , path , safe)) return true;
                }
                else if(path[it]) return true;
            }  
        safe[node] = true;
        path[node] = false;
        return false;
    }
   

    public List<Integer> eventualSafeNodes(int[][] graph) {
        // just we need to keep track that for each node I have to find whether there is cycle formation possible or not

        V = graph.length;
        List<List<Integer>> adj = new ArrayList<>();
        boolean[] vis = new boolean[V];
        boolean[] path = new boolean[V];
        boolean[] safe = new boolean[V];
        for(int i = 0 ;i < V ;i++){
            adj.add(new ArrayList<>());
        }

        for( int i = 0; i < V ; i++){
            for( int neighbour : graph[i]){
                adj.get(i).add(neighbour);
            }
        }

        for( int i = 0; i < V ; i++){
            if(!vis[i] && dfs(i , adj , vis , path , safe) == false){
               ans.add(i);
            } 
        }
        List<Integer> ans = new ArrayList<>();
        for( int i = 0; i < V ; i++){
            if(safe[i]) ans.add(i);
        }
        return ans;
    }
}