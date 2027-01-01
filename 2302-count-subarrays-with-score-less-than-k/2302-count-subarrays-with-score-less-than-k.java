class Solution {
    public long countSubarrays(int[] nums, long k) {

        long cnt = 0;
        long sum =0;

        int l = 0;
        int r = 0;

        while(r<nums.length)
        {
            // grow : 
            sum+=nums[r];
            long prd = sum*(r-l+1);
           

            //shrink
            while(prd>=k)
            {
                sum-=(nums[l++]);
                prd =sum*(r-l+1);

            }
             if(prd<k)
            {
                cnt+=(r-l+1);
            }
            r++;

        }

        // if(l<r-1) 
        // {
        //     return cnt+();
        // }
        return cnt;
        
    }
}