class Solution{
    public ArrayList<Integer> minHeightRoot(ArrayList<ArrayList<Integer>> adj){
        int n=adj.size();
        
        ArrayList<Integer> res=new ArrayList<>();
        if(n == 1){
            res.add(0);
            return res;
        }
        
        Queue<Integer> q=new LinkedList<>();
        int[] indegree=new int[n];
        for(int i=0; i<n; i++){
            indegree[i]=adj.get(i).size();
            if(indegree[i] == 1){
                q.offer(i);
            }
        }
        
        int rem=n;
        while(rem>2){
            int size=q.size();
            rem-=size;
            
            while(size-->0){
                int curr=q.poll();
                
                for(int it: adj.get(curr)){
                    indegree[it]--;
                    
                    if(indegree[it] == 1){
                        q.offer(it);
                    }
                }
            }
            
        }
        

        while(!q.isEmpty()){
            int curr=q.poll();
            res.add(curr);
        }
        
        return res;
        
        
        
    }
}