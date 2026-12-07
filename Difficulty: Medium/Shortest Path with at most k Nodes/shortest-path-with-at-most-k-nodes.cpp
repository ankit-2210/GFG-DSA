class Solution{
    public:
    int findCheapestCost(int v, vector<vector<int>> &e, int src, int dst, int k){
        if(dst>v)
            return -1;
            
        k=k+1;
        vector<pair<int, int>> adj[v];
        for(auto it: e){
            adj[it[0]].push_back({it[1], it[2]});
        }
        
        queue<pair<int, int>> q;
        vector<int> prices(v, -1);
        
        q.push({src, 0});
        prices[src]=0;
        while(!q.empty()){
            if(k == 0)
                break;
                
            int size=q.size();
            while(size--){
                int node=q.front().first;
                int cost=q.front().second;
                q.pop();
                
                
                for(auto it: adj[node]){
                    if(prices[it.first] == -1 || cost+it.second<prices[it.first]){
                        prices[it.first]=cost+it.second;
                        q.push({it.first, cost+it.second});
                    }
                }
                
                
            }
            
            k--;
            
        }
        
        return prices[dst];
        
    }
};