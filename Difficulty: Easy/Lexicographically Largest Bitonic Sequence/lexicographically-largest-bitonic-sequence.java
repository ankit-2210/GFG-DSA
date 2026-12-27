class Solution{
    public int[] bitonicArray(int n, int l, int r){
        
        if(n>(r-l)*2+1)
            return new int[]{-1};
        
        int dec=Math.min(n-1, r-l+1);
        int inc=n-1-dec;
        
        int[] res=new int[n];
        int i=0;
        while(inc>0){
            res[i++]=r-1-inc;
            inc--;
        }
        
        res[i++]=r-1;
        while(r>=l && dec>0){
            res[i++]=r;
            dec--;
            r--;
        }
        
        return res;
        
        
    }
}

// Time: