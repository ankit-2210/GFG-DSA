class Solution{
    ArrayList<Integer> addOne(int[] arr){
        int n=arr.length;
        
        ArrayList<Integer> res=new ArrayList<>();
        int carry=1;
        for(int i=n-1; i>=0; i--){
            if(arr[i]+carry<=9){
                res.add(arr[i]+carry);
                carry=0;
            }
            else{
                res.add(0);
                carry=1;
            }
        }
        
        if(carry == 1){
            res.add(1);
        }
        
        Collections.reverse(res);
        return res;
        
        
    }
}