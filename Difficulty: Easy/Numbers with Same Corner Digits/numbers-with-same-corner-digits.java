class Solution{
    int getFirst(int num){
        while(num>=10){
            num/=10;
        }
        
        return num;
    }
    
    int solve(int x){
        
        if(x<10)
            return x;
        
        int temp=x/10;
        int res=temp+9;
        
        int first=getFirst(x);
        int last=x%10;
        
        if(last<first){
            res--;
        }
        
        return res;
    }
    
    int numbersInRange(int l, int r){
        
        if(l>r)
            return 0;
            
        return solve(r)-solve(l-1);
        
        
    }
};