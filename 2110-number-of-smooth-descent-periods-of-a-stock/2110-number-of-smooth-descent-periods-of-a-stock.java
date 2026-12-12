class Solution 
{
    public long getDescentPeriods(int[] prices)
     {
        long cnt = 0;
        
        if(prices.length==1) return 1;
        int i =0;
         int  j;

        for( j = 1;j<prices.length;j++)
        {
            if(prices[j]!=prices[j-1]-1)
            {
                int n = j-i;
                   long a = (long)n * (n+1);
                cnt+= (a/2);
                
                i=j;
            }
        }

        int n = j-i;
         long a = (long)n * (n+1);
        cnt+= (a/2);
        return cnt;
    }
}