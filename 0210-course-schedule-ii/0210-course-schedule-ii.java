class Solution {
    public int[] findOrder(int V , int[][] arr) {
        // topo sort and return the ordering/
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for( int i = 0; i < V ; i++){
            adj.add(new ArrayList<>());
        }

        for( int[] edge : arr){
            int u = edge[0];
            int v = edge[1];

            adj.get(v).add(u);
        }

        int[] indegree = new int[V];

        for( int i = 0; i < V ; i++){
            for( int it : adj.get(i)){
                indegree[it]++;
            }
        }

        Queue<Integer> q = new LinkedList<>();
        for( int i = 0; i < V ; i++){
            if(indegree[i] == 0) q.add(i);
        }
        
        List<Integer> ans = new ArrayList<>();
        while(!q.isEmpty()){
            int node = q.poll();
            ans.add(node);

            for( int it : adj.get(node)){
                indegree[it]--;
                if(indegree[it] == 0){
                    q.add(it);
                }
            }
        }

        return (ans.size() == V ? ans.stream().mapToInt(Integer::intValue).toArray() : new int[]{});
    }
}