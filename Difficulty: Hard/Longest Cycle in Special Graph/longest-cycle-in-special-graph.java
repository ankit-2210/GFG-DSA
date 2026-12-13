class Solution{
    public int longestCycle(ArrayList<ArrayList<Integer>> adj){
        int n=adj.size();
        
        if(n == 0)
            return -1;
        
        int[] indegree=new int[n];
        boolean[] visited=new boolean[n];

        for(int i=0; i<n; i++){
            for(int it: adj.get(i)){
                indegree[it]++;
            }
        }
        
        Queue<Integer> q=new LinkedList<>();
        for(int i=0; i<n; i++){
            if(indegree[i] == 0){
                q.offer(i);
            }
        }
        
        while(!q.isEmpty()){
            int curr=q.poll();
            visited[curr]=true;
            
            for(int it: adj.get(curr)){
                indegree[it]--;
                if(indegree[it] == 0){
                    q.offer(it);
                }
            }
        }
        
        int res=-1;
        for(int i=0; i<n; i++){
            if(!visited[i]){
                int count=0;
                int curr=i;
                
                while(!visited[curr]){
                    visited[curr]=true;
                    count++;
                    
                    for(int it: adj.get(curr)){
                        curr=it;
                    }
                }
                
                res=Math.max(res, count);
            }
            
        }
        
        return res;
        
        
        
    }
}