class Solution{
    public ArrayList<Integer> addArrays(int[] arr1, int[] arr2){
        int n=arr1.length;
        int m=arr2.length;
        
        ArrayList<Integer> res=new ArrayList<>();
        int i=n-1, j=m-1;
        int carry=0;
        while(i>=0 && j>=0){
            int sum=arr1[i]+arr2[j]+carry;
            res.add(sum%10);
            carry=sum/10;
            
            i--;
            j--;
        }
        
        while(i>=0){
            int sum=arr1[i]+carry;
            res.add(sum%10);
            carry=sum/10;
            i--;
        }
        while(j>=0){
            int sum=arr2[j]+carry;
            res.add(sum%10);
            carry=sum/10;
            j--;
        }
        
        if(carry>0){
            res.add(carry);
        }
        
        Collections.reverse(res);
        return res;
        
    }
}