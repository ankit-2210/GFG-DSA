class Solution{
    public int[] pointCounts(int n, int[][] iter){
        
        int[] prefix=new int[n];
        for(int[] it: iter){
            int l=it[0];
            int r=it[1];
            int count=it[2];
            
            prefix[l] += count;
            if(r+1<n)
                prefix[r+1] -= count;
        }
        
        for(int i=1; i<n; i++){
            prefix[i] += prefix[i-1];
        }
        
        return prefix;
        
        
    }
}