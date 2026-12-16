class Solution{
    void solve(int node, ArrayList<ArrayList<Integer>> adj, boolean[] visited, int n){
        visited[node]=true;
        
        for(int it: adj.get(node)){
            if(!visited[it]){
                solve(it, adj, visited, n);
            }
        }
        
        
    }
    
    public int isEulerCircuit(ArrayList<ArrayList<Integer>> adj){
        int n=adj.size();
    
        int start=-1;
        for(int i=0; i<n; i++){
            if(!adj.get(i).isEmpty()){
                start=i;
                break;
            }
        }
        
        if(start == -1)
            return 2;
        
        boolean[] visited=new boolean[n];
        solve(start, adj, visited, n);
        
        int odd=0;
        for(int i=0; i<n; i++){
            if(!visited[i] && !adj.get(i).isEmpty())
                return 0;
            
            if(adj.get(i).size()%2 != 0){
                odd++;
            }
        }
        
        if(odd == 0)
            return 2;
            
        if(odd == 2)
            return 1;
        
        return 0;
        
    }
}