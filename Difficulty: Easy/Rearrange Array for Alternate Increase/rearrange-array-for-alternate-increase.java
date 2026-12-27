class Solution{
    public boolean formatArray(int[] arr){
        int n=arr.length;
        
       Arrays.sort(arr);
       int mid=(n+1)/2;
       int i=0, j=mid;
       while(i<mid && j<n){
            if(arr[i]>=arr[j])
                return false;
            
            i++;
            j++;
       }
       
       return true;
        
    }
}