class Solution{
    public int getMinDiff(int[] arr, int k){
        int n=arr.length;
        
        if(n == 1)
            return 0;
            
        Arrays.sort(arr);
        
        int res=arr[n-1]-arr[0];
        int small=arr[0]+k;
        int large=arr[n-1]-k;
        
        for(int i=0; i<n-1; i++){
            int mn=Math.min(small, arr[i+1]-k);
            int mx=Math.max(large, arr[i]+k);
            
            if(mn<0)
                continue;
                
            res=Math.min(res, mx-mn);
        }
        
        return res;
        
    }
}
