class Solution{
    int solve(int idx, int prev, List<Integer> arr, int[][] dp, int n){
        if(idx>=n)
            return 0;
            
        if(dp[idx][prev] != -1)
            return dp[idx][prev];
            
        int a=Integer.MIN_VALUE, b=Integer.MIN_VALUE;
        a=arr.get(idx)+solve(idx+1, 0, arr, dp, n);
        
        if(prev != 1){
            b=solve(idx+1, 1, arr, dp, n);
        }
        
        dp[idx][prev]=Math.max(a, b);
        return dp[idx][prev];
    }
    
    public int maxSum(List<Integer> arr){
        int n=arr.size();
        
        int[][] dp=new int[n+1][2];
        for(int[] row: dp){
            Arrays.fill(row, -1);
        }
        return solve(0, 0, arr, dp, n);
        
        
    }
}