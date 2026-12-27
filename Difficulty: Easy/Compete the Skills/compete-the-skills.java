class Solution{
    public List<Integer> scores(List<Integer> a, List<Integer> b){
        int n=a.size();
        
        int ta=0, tb=0;
        for(int i=0; i<n; i++){
            if(a.get(i)>b.get(i)){
                ta++;
            }
            else if(a.get(i)<b.get(i)){
                tb++;
            }
        }
        
        return Arrays.asList(ta, tb);
        
    }
}