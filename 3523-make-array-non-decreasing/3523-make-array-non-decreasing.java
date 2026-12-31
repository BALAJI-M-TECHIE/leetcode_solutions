class Solution {
    public int maximumPossibleSize(int[] nums) {

        // if(nums.length == 1) return 1;
        // if(nums.length == 2 && nums[0]<=nums[1]) return 2 ; else if(nums.length==2) return 1;

        // boolean flag = true;
        // for(int i =0;i<nums.length-1;i++)
        // {
        //     if(nums[i]>nums[i+1]) 
        //     {
        //         flag = false;
        //         break;
        //     } 
        // }

        // if(flag) return nums.length;
        
                int cnt = 0;

                //  reverse iteration makes condition difficult - > ex : [19,80,63,74]
        for(int i =0;i<nums.length-1;i++)
        {
            
            if(nums[i]>nums[i+1])
            {
                cnt++;
                nums[i+1] = nums[i];
            }            
        }

        return nums.length-cnt;
        
        
    }
}