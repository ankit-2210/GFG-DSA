class Solution{
    public ArrayList<Integer> largestPermutation(int[] arr){
        int n=arr.length;
        
        Deque<Integer> dq=new ArrayDeque<>();
        for(int i=0; i<n; i++){
            if(dq.isEmpty() || dq.peekFirst()>arr[i]){
                dq.addLast(arr[i]);
            }
            else if(dq.peekFirst()<=arr[i]){
                dq.addFirst(arr[i]);
            }
        }
        
        return new ArrayList<>(dq);
        
        
    }
}