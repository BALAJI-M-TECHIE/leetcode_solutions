class Solution {
    public long countFairPairs(int[] nums, int lower, int upper) {
        

        // BRUTE FORCE -- TLE : 
        /*  
        int cnt =0;
        for(int i =0;i<nums.length;i++)
        {
            for(int j =i+1;j<nums.length;j++)
            {
                if(lower<=(nums[i]+nums[j]) && (nums[i]+nums[j])  <=upper)
                {
                    cnt++;
                }
            }
        }

        return cnt;
        */


//  SORTED THE ARRAY AND GOING WITH ATMOST METHOD 
Arrays.sort(nums);
 return atMost(nums,upper)-atMost(nums,lower-1);
             
        
    }

    long atMost(int[] nums,int upper)
    {
        
           int i = 0;
        int j =nums.length-1;
        long count = 0;

        while(i<j)
        {
            int sum = nums[i]+nums[j];
            if(sum<=upper)
            {
                count+=(j-i);
                i++;
              
            }
            else if(sum>upper)
            {
                j--;
            }
        
        }

        return count;
    }
}