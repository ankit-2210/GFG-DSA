import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;

class Solution{
    int solve(int i, int j, int[][] dp, String s1, String s2, int n, int m, AtomicInteger res){
        if(i>=n || j>=m)
            return 0;
            
        if(dp[i][j] != -1)
            return dp[i][j];
            
            
        int take=0;
        if(s1.charAt(i) == s2.charAt(j)){
            take=1+solve(i+1, j+1, dp, s1, s2, n, m, res);
            res.set(Math.max(res.get(), take));
        }
        
        int exec1=solve(i+1, j, dp, s1, s2, n, m, res);
        int exec2=solve(i, j+1, dp, s1, s2, n, m, res);
        
        dp[i][j]=take;
        return dp[i][j];
    }
    
    public int longCommSubstr(String s1, String s2){
        int n=s1.length();
        int m=s2.length();
        
        int[][] dp=new int[n+1][m+1];
        for(int[] row: dp){
            Arrays.fill(row, -1);
        }
        
        AtomicInteger res=new AtomicInteger(0);
        solve(0, 0, dp, s1, s2, n, m, res);
        
        return res.get();
    }
}