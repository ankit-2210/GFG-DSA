import java.util.*;

class Solution{
    static final int mod=1000000007;
    
    public int findNthTerm(int n, int[] arr){
        int k=arr.length;
        
        LinkedList<Long> dq=new LinkedList<>();
        for(int val: arr){
            dq.addLast((long)val);
        }
        
        int i=0, j=k;
        long prefix=1;
        while(j<=n){
            if(i == 0){
                ListIterator<Long> it=dq.listIterator(k);
                
                long suffix=1;
                while(it.hasPrevious()){
                    suffix=(suffix*it.previous())%mod;
                    it.set(suffix);
                }
                
                i=k;
                prefix=1;
            }
            
            long term=(dq.getFirst()*prefix)%mod;
            dq.removeFirst();
            i--;
            
            dq.addLast(term);
            prefix=(prefix*term)%mod;
            j++;
        }
        
        return dq.getLast().intValue();
        
    }
}