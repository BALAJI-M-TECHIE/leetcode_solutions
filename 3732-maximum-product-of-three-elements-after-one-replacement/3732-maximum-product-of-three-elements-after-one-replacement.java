class Solution 
{
    public long maxProduct(int[] nums) 
    {
         
/*
// THE BELOW CODE WORKS FOR THE SUBARRAY BUT IN THE QUESTION THEY ASKED COMBINARTION OF 3 ELEMENTS  : 
// TRYING SLIDING WINDOW :  
        int k = 3;
        long fin = -1;
        int min_ind = 0;
        long prod = 1;
        for(int i=0;i<nums.length;i++)
        {   
            if(nums[i] == 0)
            {
                prod*=nums[min_ind];
                min_ind = i;
            }
            if(nums[i]<0 && nums[min_ind]<=nums[i])
            {
                prod*=nums[min_ind];
                min_ind = i;
            }
            if(min_ind !=i) 
            {
                prod*=nums[i];
            }

            k--;
            if(k == 0)
            {
                k=3;
                long cur = Math.max(range_l*prod, range_r*prod);
                fin = Math.max(fin,cur);
            }
        }

        return fin;

*/


    int range_l = -(int)Math.pow(10,5);
    int range_r = (int)Math.pow(10,5);
    Arrays.sort(nums);

    long left = -1;
    if(nums[1] == 0)
    {
         left =(long) nums[0]*nums[2];
    }
    else
    {
          left =(long) nums[0]*nums[1];
    }
    
    long exp = Math.abs((long)nums[0]*nums[nums.length-1])*range_r;

    long left_max = Math.abs(left)*range_r;
    long right = (long)nums[nums.length-1]* nums[nums.length-2];
    long right_max = Math.abs(right)*range_r;
    left_max = Math.max(left_max,right_max);


    return Math.max(left_max,exp);





    }
}