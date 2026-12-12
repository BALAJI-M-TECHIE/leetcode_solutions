class Solution 
{
    public long zeroFilledSubarray(int[] nums) 
    {
        long cnt = 0;
        
        if(nums.length== 1 && nums[0] == 0 ) return 1;
       

         int i =-1;
         int  j;

        for( j = 0;j<nums.length;j++)
        {
            // initilaize for the i value 
            if(nums[j]==0 && i==-1 )
            {
                i = j;
            }

            if(nums[j]!=0 && i !=-1)
            {
                int n = j-i;
                long a = (long)n * (n+1);
                cnt+= (a/2);
                
                i=-1;
            }
        }
        
        if(i!=-1)
        {
            int n = j-i;
            long a = (long)n * (n+1);
            cnt+= (a/2); 
        }

        return cnt;
    }
}