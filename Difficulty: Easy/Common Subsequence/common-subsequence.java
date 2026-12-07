class Solution{
    public boolean commonSubseq(String s1, String s2){
        int n=s1.length();
        int m=s2.length();
        
        HashMap<Character, Integer> mp=new HashMap<>();
        for(int i=0; i<n; i++){
            char ch=s1.charAt(i);
            mp.put(ch, mp.getOrDefault(ch, 0)+1);
        }
        
        boolean flag=false;
        for(int i=0; i<m; i++){
            char ch=s2.charAt(i);
            if(mp.containsKey(ch)){
                flag=true;
                break;
            }
        }
        
        if(flag == true)
            return true;
        
        return false;
    }
}