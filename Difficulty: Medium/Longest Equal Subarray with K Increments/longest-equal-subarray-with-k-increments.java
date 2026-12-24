import java.util.*;

class Solution{
    public int longestEqualK(int[] arr, int k){
        int n=arr.length;
        
        Deque<Integer> dq=new ArrayDeque<>();
        int i=0, j=0;
        long sum=0;
        int res=0;
        
        while(j<n){
            sum += arr[j];
            
            while(!dq.isEmpty() && arr[dq.peekLast()]<=arr[j]){
                dq.pollLast();
            }
            
            dq.offerLast(j);
            
            while(!dq.isEmpty() && (long)arr[dq.peekFirst()]*(j-i+1)-sum>k){
                sum -= arr[i];
                if(dq.peekFirst() == i){
                    dq.pollFirst();
                }
                
                i++;
            }
            
            
            res=Math.max(res, j-i+1);
            j++;
        }
        
        return res;
        
        
    }
}