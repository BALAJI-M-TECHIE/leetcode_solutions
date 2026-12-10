class Solution {
    public int[] productExceptSelf(int[] nums) {
        
        int len = nums.length;
        int[] pre = new int[len];
        int[] suf = new int[len];

        for(int i =0;i<len;i++)
        {
            if(i==0)
            {
                pre[i]=0;
            }

            else
            {
                if(i!=1)
                {
                pre[i]=pre[i-1]*nums[i-1];
                }
                else
                {
                    pre[i]=nums[i-1];
                }
            }
        }

        for(int i = len-1;i>=0;i--)
        {
            if(i==len-1)
            {
                suf[i]=0;
            }
            else
            {
                if(i==len-2)
                {
                    suf[i]=nums[i+1];
                }
                else
                {
                    suf[i]=suf[i+1]*nums[i+1];
                }
            }
        }
        

        for(int i = 0;i<len;i++)
        {
            if(i == 0)
            {
                nums[i]=suf[i];
            }
            else if(i==len-1)
            {
                nums[i]=pre[i];
            }
            else
            {
                 nums[i]=pre[i]*suf[i];
            }
           
        }

        return nums;
    }
}