class Solution {
    public int triangularSum(int[] nums) {
        if(nums.length == 1 ) return nums[0];

        return triSum(nums,nums.length);
    }

    // recursion till length ==1 ;

    int triSum(int[] nums,int len)
    {
        if(len == 1) return nums[0];

        for(int i =1;i<len;i++)
        {
            nums[i-1]=((nums[i]+nums[i-1])%10);
        }

       return triSum(nums,len-1);
    } 
}