class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        

        int sum =0 ;
        int len = Integer.MAX_VALUE;


        int i =0;
        int j = 0;

        while(i<=j && j<nums.length)
        {
           
                sum+=nums[j];
                j++;

            while (i<=j && sum >= target)
            {
                len = Math.min(len,j-i);
               
                sum-=nums[i]; i++;
            }
        
        }

        // len = Math.min(len,j-i+1);
if(len == Integer.MAX_VALUE) return 0;
return len;

    }
}