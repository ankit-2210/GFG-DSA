class Solution{
    public ArrayList<Integer> findElements(int[] arr){
        int n=arr.length;
        
        Arrays.sort(arr);
        ArrayList<Integer> res=new ArrayList<>();
        for(int i=0; i<n-2; i++){
            res.add(arr[i]);
        }
        
        return res;
        
    }
};