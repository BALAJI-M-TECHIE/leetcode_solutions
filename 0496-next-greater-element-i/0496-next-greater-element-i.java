class Solution 
{
    public int[] nextGreaterElement(int[] nums1, int[] nums2) 
    {
        
        int[] next_greater = new int[nums2.length];

        Stack<Integer> sb = new Stack<>();

        next_greater[nums2.length-1] = -1;
        sb.push(nums2[nums2.length-1]);

        int i = nums2.length-2;
        while(i>-1)
        {
            if(nums2[i]<sb.peek())
            {
                next_greater[i]=sb.peek();
                sb.push(nums2[i]);
            }
            else
            {
                while(!sb.isEmpty() && sb.peek()<nums2[i])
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
        }

        
        int j =0;
        int[] res = new int[nums1.length];
        for(int x : nums1)
        {
            for(int k = 0;k<nums2.length;k++)
            {
                if(x == nums2[k])
                {
                    res[j++]=next_greater[k];
                }
            }
        }

        return res;
    }
}