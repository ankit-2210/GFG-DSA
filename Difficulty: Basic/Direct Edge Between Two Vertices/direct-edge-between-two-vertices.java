class Solution{
    public boolean checkEdge(ArrayList<ArrayList<Integer>> adj, int u, int v){
        
        return adj.get(u).contains(v);
        
        
    }
}