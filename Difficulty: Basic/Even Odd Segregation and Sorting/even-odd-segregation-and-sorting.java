class Solution{
    void segregateEvenOdd(int arr[]){
        int n=arr.length;
        
        int low=0, high=n-1;
        while(low<=high){
            if(arr[low]%2 != 0){
                if(arr[high]%2 == 0){
                    int temp=arr[low];
                    arr[low]=arr[high];
                    arr[high]=temp;
                }
                else{
                    high--;
                }
            }
            else{
                low++;
            }
            
        }
        
        Arrays.sort(arr, 0, low);
        Arrays.sort(arr, low, n);
        
        
    }
}