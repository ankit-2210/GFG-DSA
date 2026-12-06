class Solution{
    public ArrayList<ArrayList<Integer>> findAncestors(ArrayList<ArrayList<Integer>> adj){
        int n=adj.size();
        
        ArrayList<HashSet<Integer>> ancestors=new ArrayList<>();
        int[] indegree=new int[n];
        Queue<Integer> q=new LinkedList<>();
        
        for(int i=0; i<n; i++){
            ancestors.add(new HashSet<>());
        }
        
        for(int u=0; u<n; u++){
            for(int v: adj.get(u)){
                indegree[v]++;
            }
        }
        
        for(int i=0; i<n; i++){
            if(indegree[i] == 0){
                q.add(i);
            }
        }
        
        int count=0;
        while(!q.isEmpty()){
            int u=q.poll();
            count++;
            
            for(int v: adj.get(u)){
                for(int anc: ancestors.get(u)){
                    ancestors.get(v).add(anc);
                }
                
                ancestors.get(v).add(u);
                
                if(--indegree[v] == 0){
                    q.add(v);
                }
            }
            
        }
        
        if(count != n)
            return new ArrayList<>();
        
        ArrayList<ArrayList<Integer>> res=new ArrayList<>();
        for(int i=0; i<n; i++){
            ArrayList<Integer> list=new ArrayList<>(ancestors.get(i));
            Collections.sort(list);
            
            res.add(list);
        }
        
        return res;
        
        
        
    }
}