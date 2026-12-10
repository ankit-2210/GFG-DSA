class Solution{
    int solve(int node, ArrayList<ArrayList<Integer>> adj, int n){
        int[] dist=new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);
        
        int[] parent=new int[n];
        Arrays.fill(parent, -1);
        
        Queue<Integer> q=new LinkedList<>();
        q.offer(node);
        dist[node]=0;
        
        int res=Integer.MAX_VALUE;
        while(!q.isEmpty()){
            int curr=q.poll();
            
            for(int it: adj.get(curr)){
                if(dist[it] == Integer.MAX_VALUE){
                    dist[it]=dist[curr]+1;
                    parent[it]=curr;
                    q.offer(it);
                }
                else if(parent[it] != curr && parent[curr] != it){
                    res=Math.min(res, dist[curr]+dist[it]+1);
                }
            }
            
        }
        
        return res;
    }
    
    
    public int shortCycle(ArrayList<ArrayList<Integer>> adj){
        int n=adj.size();
        
        int res=Integer.MAX_VALUE;
        for(int i=0; i<n; i++){
            res=Math.min(res, solve(i, adj, n));
        }
        
        if(res == Integer.MAX_VALUE)
            return -1;
        
        return res;
        
    }
}