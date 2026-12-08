class Solution{
    public int primMST(ArrayList<ArrayList<ArrayList<Integer>>> adj){
        int n=adj.size();
        
        PriorityQueue<int[]> pq=new PriorityQueue<>((a, b)-> a[0]-b[0]);
        boolean[] visited=new boolean[n];
        
        int res=0;
        pq.add(new int[]{0, 0});
        while(!pq.isEmpty()){
            int[] curr=pq.poll();
            int wt=curr[0];
            int u=curr[1];
            
            if(visited[u])
                continue;
                
            res += wt;
            visited[u]=true;
            for(ArrayList<Integer> it: adj.get(u)){
                if(!visited[it.get(0)]){
                    pq.add(new int[]{it.get(1), it.get(0)});
                }
            }
            
            
            
        }
        
        return res;
        
        
        
        
    }
}