class Solution{
    public ArrayList<Integer> decodeArray(int[] p){
        int n=p.length;
        
        ArrayList<Integer> res=new ArrayList<>();
        res.add(p[0]);
        for(int i=1; i<n; i++){
            int diff=p[i]-p[i-1];
            res.add(diff);
        }
        
        return res;
        
    }
}