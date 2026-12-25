class Solution{
    public String sortString(String s){
        int n=s.length();
        
        char[] ch=s.toCharArray();
        Arrays.sort(ch);
        
        s=new String(ch);
        return s;
        
    }
}