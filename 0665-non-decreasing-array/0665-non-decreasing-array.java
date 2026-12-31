class Solution {
    public boolean checkPossibility(int[] nums) 
    {
        // VERY GOOD PROBLEM : AND TRICKY TOO : 
        // THIS APPROACH WONT WORKS FOR THIS TEST CASE : 
        // [3,4,2,3]  - FALSE 
        /* 
        int cnt = 0;

        for(int i =1;i<nums.length;i++)
        {
            if(nums[i-1]>nums[i])
            {
                cnt++;
            }
        }



        if(cnt <= 1) return true;
        return false;

        */


        /* THIS BELOW APPROACH ALSO FAILED AT THIS TEST CASE :  [5,7,1,8] -  TRUE : 

        int cnt = 0;
        int large = nums[nums.length-1];
        int pivot_idx = -1;
        for(int i =nums.length-2;i>=0;i--)
        {
              if(pivot_idx!=-1 )
            {
                if(nums[i]<=nums[pivot_idx])
                {
                    pivot_idx=-1;
                }
                else 
                {
                    return false;
                }
            }

            if(nums[i]<=large)
            {
                large = nums[i];
            }
            else 
            {
                cnt++;
                pivot_idx = i+1;
            }

          
        }

        if(cnt>1) return false;
        return true;
        */

// this wont works this : [-1,4,2,3] - true 
       /* int cnt = 0;
        for(int i =1;i<nums.length;i++)
        {
            if(nums[i-1]>nums[i])
            {
                cnt++;
                if((i-2)>-1 && nums[i-2]<nums[i-1])
                nums[i]=nums[i-1];
                else
                nums[i-1]=nums[i];
            }
        }

        return cnt<2;  */



/*
        int cnt = 0;
        int idx = -1;

        for(int i = 1;i<nums.length;i++)
        {
            if(idx !=-1 && nums[idx]>nums[i])
            {
                cnt++;
                idx=-1;
            }
            else if(idx == -1 && nums[i-1]>nums[i])
            {
                cnt++;
                if((i-2)>-1)
                {idx = i-2;}
            }
            else
            {
                idx=-1;
            }
        }

        return cnt<2;  */

/*

        int cnt =0;

        for(int i =1;i<nums.length;i++)
        {
            if(nums[i-1]>nums[i])
            {
                cnt++;
                if(i-1 == 0)
                {
                    continue;
                }
                else if(i+1<nums.length && !(nums[i+1]<nums[i-1]))
                {
                    nums[i]=nums[i-1];
                }
                else
                {
                    return false;
                }
            }
        }

        */

        // IDEA -- PUT THE ELEMENTS IN THE ARRAYLIST _ JUST REMOVE THE ELEMENT WHICH IS NOT IN PROPER ORDER : 

        // reverse iteration : 
        //ArrayList<Integer> al =  new ArrayList<>();

        int cnt = 0;
        for(int i =nums.length-1;i>=0;i--)
        {
            if((i-1)>-1 && nums[i]>=nums[i-1]) 
            {
                continue;
            }

            else 
            {
               

                if((i+1)<nums.length && ((i-1)>-1) && nums[i-1]<nums[i+1])
                {      cnt++;           
                    nums[i]=nums[i+1];
                }

                else 
                {
                    
                    if((i-1)>-1 && (i!=nums.length-1))
                    {
                        cnt++;
                        nums[i-1] = nums[i]; 
                    }
                    else if((i-1)>-1 && (i==nums.length-1))
                    {
                        cnt++;
                        nums[i]=nums[i-1];
                    }
                }
            }
        }

        return cnt<2;
    }
}
