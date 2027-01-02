class Solution {
    public long extremumRatioSum(int[] nums) {
        long cnt = 0;

            int i =0;
            int j =0;
            int num = nums[0];
           while(j<nums.length)
            { 
                if(nums[j]!=num)
                {
                    long len = j-i;
                    cnt+=((len*(len+1))/2);
                    num = nums[j];

                 i=j;
                }
               
                j++;
            }
        
        long len = j-i;
        return cnt+((len*(len+1))/2);
    }
}