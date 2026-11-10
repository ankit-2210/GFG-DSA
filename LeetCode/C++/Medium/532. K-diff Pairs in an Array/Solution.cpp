class Solution {
public:
    int findPairs(vector<int>& nums, int k) {
        int n = nums.size();
        
        map<int, int> mp;
        for(int i=0; i<n; i++){
            mp[nums[i]]++;
        }
        
        int count=0;
        if(k == 0){
            for(auto i: mp){
                if(mp[i.first] > 1)
                    count += 1;
            }    
        }
        else{
            for(auto i: mp){
                if(mp.find(i.first+k) != mp.end()){
                    if(mp[i.first+k] > 0)
                        count += 1;
                }
            }
        }
            
        return count;
        
    }
};