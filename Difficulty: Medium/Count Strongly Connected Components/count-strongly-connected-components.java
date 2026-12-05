class Solution{
    void solve(int u, ArrayList<ArrayList<Integer>> adj, boolean[] visited, Stack<Integer> st){
        visited[u]=true;
        
        for(int v: adj.get(u)){
            if(!visited[v]){
                solve(v, adj, visited, st);
            }
        }
        
        st.push(u);
    }
    
    void solve1(int u, ArrayList<ArrayList<Integer>> transpose, boolean[] visited){
        visited[u]=true;
        for(int v: transpose.get(u)){
            if(!visited[v]){
                solve1(v, transpose, visited);
            }
        }
    }
    
    
    public int countSCC(ArrayList<ArrayList<Integer>> adj){
        int n=adj.size();
        
        ArrayList<ArrayList<Integer>> transpose=new ArrayList<>();
        for(int i=0; i<n; i++){
            transpose.add(new ArrayList<>());
        }
        
        for(int u=0; u<n; u++){
            for(int v: adj.get(u)){
                transpose.get(v).add(u);
            }
        }
        
        Stack<Integer> st=new Stack<>();
        boolean[] visited=new boolean[n];
        
        for(int i=0; i<n; i++){
            if(!visited[i]){
                solve(i, adj, visited, st);
            }
        }
        
        Arrays.fill(visited, false);
        int res=0;
        while(!st.empty()){
            int u=st.pop();
            
            if(!visited[u]){
                solve1(u, transpose, visited);
                res++;
            }
            
        }
        
        return res;
        
        
    }
}