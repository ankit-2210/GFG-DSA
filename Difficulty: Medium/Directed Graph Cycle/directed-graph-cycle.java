class Solution{
    public boolean isCyclic(ArrayList<ArrayList<Integer>> adj){
        int n=adj.size();
        
        int[] indegree=new int[n];
        Queue<Integer> q=new LinkedList<>();
        
        int visited=0;
        for(int i=0; i<n; i++){
            for(int v: adj.get(i)){
                indegree[v]++;
            }
        }
        
        for(int i=0; i<n; i++){
            if(indegree[i] == 0){
                q.add(i);
            }
        }
        
        while(!q.isEmpty()){
            int curr=q.poll();
            
            visited++;
            for(int it: adj.get(curr)){
                indegree[it]--;
                if(indegree[it] == 0){
                    q.add(it);
                }
            }
            
        }
        
        if(visited != n)
            return true;
        
        return false;
        
    }
}