class Solution {
    public int pivotIndex(int[] nums) {
/*
        if(nums.length == 2)
        {
            return -1;
        }

        int i =0;
        int j = nums.length-1;
        int i_sum =0;
        int j_sum=0;

        while((i!=(j-2)) )
        {
            if(i_sum<j_sum)
            {
               //// i++;
                i_sum += nums[i];
                i++;
                

            }

            else if(i_sum>j_sum)
            {
               // j--;
                j_sum += nums[j];
                j--;
            }

            else if(i_sum != j_sum)
            {
                if(i+1 == j-1)
                {
                    break;
                }
            }
            else
            {
                i_sum += nums[i];
                j_sum += nums[j]; i++;j--;
            }
        }

        return i+1;  */

        int len = nums.length;
        int[] pre= new int[len];
        pre[0]=nums[0];
        for(int i = 1;i<len;i++)
        {
            pre[i]=pre[i-1]+nums[i];
        }

        int ind = -1;
        for(int i = 0 ; i<len;i++)
        {
            int left = ((i-1)<0)?0:pre[i-1];
            int right = pre[len-1]-pre[i];
            if(left == right)
            {
                return i;
            }
        }
        return ind ;
    }
}