class Solution{
    public int nodeLevel(ArrayList<ArrayList<Integer>> adj, int x){
        int n=adj.size();
        
        Queue<Integer> q=new LinkedList<>();
        q.offer(0);
        
        boolean[] visited=new boolean[n];
        visited[0]=true;
        
        int[] dist=new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[0]=0;
        
        while(!q.isEmpty()){
            int curr=q.poll();
                
            if(curr == x)
                return dist[curr];
    
            for(int it: adj.get(curr)){
                if(!visited[it]){
                    visited[it]=true;
                    dist[it]=1+dist[curr];
                    q.offer(it);
                }
            }
        }
        
        return -1;
        
    }
}