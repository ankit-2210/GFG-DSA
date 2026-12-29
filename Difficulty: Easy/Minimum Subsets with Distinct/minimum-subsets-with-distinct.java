class Solution{
    public int minSubsets(int[] arr){
        int n=arr.length;
        
        int res=Integer.MIN_VALUE;
        HashMap<Integer, Integer> mp=new HashMap<>();
        for(int i=0; i<n; i++){
            mp.put(arr[i], mp.getOrDefault(arr[i], 0)+1);
            res=Math.max(res, mp.get(arr[i]));
        }
        
        return res;
        
        
    }
}