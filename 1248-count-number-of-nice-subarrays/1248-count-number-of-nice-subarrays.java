class Solution 
{
    public int numberOfSubarrays(int[] nums, int k) 
    {
        int count_odd=0;
        int res=0;
        int start_odd_ind = -1;
   

        int i=0; // may be at even or odd too : 
        int j =0;
        while(j<nums.length)
        { 

             if(nums[j]%2==1)
            {
                count_odd++;
                if(start_odd_ind==-1)
                {
                    start_odd_ind=j;
                }
            }

             // to placce the start index : 

          while( count_odd>k)
          {
                if(nums[start_odd_ind+1]%2==1)
                {
                    start_odd_ind++;
                    break;
                }
                start_odd_ind++;
          }

            // to place the starting of the ith index 
            while(count_odd>k)
            { 
                if(nums[i]%2 == 1)
                {
                    count_odd--;
                }
                i++;

            }  

         
             if(count_odd ==k )
            {
                if(nums[i]%2==1 && nums[j]%2==1)
                {
                    res+=1;
                }
                else
                res+=(start_odd_ind-i+1);
            }
            
            j++;
        }

return res;
    }
}