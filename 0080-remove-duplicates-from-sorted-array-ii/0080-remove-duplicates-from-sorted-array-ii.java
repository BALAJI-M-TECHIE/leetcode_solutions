class Solution 
{
    public int removeDuplicates(int[] nums) 
    {
        int len = nums.length;
        int[] res = new int[len];

        int cur = nums[0];
        int count = 0;
        int index = 0;
        for(int i =0;i<len;i++)
        {
            if(cur == nums[i] && ((count+1)<3))
            {

                 res[index++]=nums[i];
                 count++;
                
            }   
               else if(cur!=nums[i])
            {
               
                cur = nums[i];
                res[index++]=nums[i];
                count=1;
                
            }
            
            
           
        }

        for(int i = 0;i<len;i++)
        {
            nums[i]=res[i];
        }
       return index;
    }
}