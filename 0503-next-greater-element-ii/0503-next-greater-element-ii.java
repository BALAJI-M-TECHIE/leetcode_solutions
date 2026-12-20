class Solution 
{
    public int[] nextGreaterElements(int[] nums)
    {
      /*  int[] next_greater = new int[nums2.length];

        Stack<Integer> sb = new Stack<>();


        int i = nums2.length-;
        while(i>-1)
        {
            if(nums2[i]<sb.peek())
            {
                next_greater[i]=sb.peek();
                sb.push(nums2[i]);
            }
            else
            {
                while(!sb.isEmpty() && sb.peek()<=nums2[i])
                {
                    sb.pop();
                }
                if(sb.isEmpty())
                next_greater[i]=-1;
                else
                next_greater[i]=sb.peek();

                sb.push(nums2[i]);
            }
            i--;  

           
        }*/
         int[] res = new int[nums.length];
        int i =0;
         while(i<nums.length)
         {
            res[i]=-1;
            for(int j = 0;j<nums.length;j++)
            {
                int ind = (i+j)%nums.length;
                if(nums[i]<nums[ind])
                {
                    res[i]=nums[ind];
                    break;
                }
            }

            i++;
         }

            return res;
    }
}