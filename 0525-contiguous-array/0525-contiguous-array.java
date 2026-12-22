class Solution 
{
    public int findMaxLength(int[] nums) 
    {
      //
      /*
      FIND ONLY THE CONSECUTIVE 0 AND THEN 1 ONLY , NOT THE MIXTURE OF EQUAL SIZE 
      
        int a = 0; // ZERO
        int b = 0; // ONE   
        int aa = 0;
        int bb = 0;

        int max = 0;
        for(int i =0;i<nums.length;i++)
        {
            if(nums[i]==0)
            {
               if(a==0)  {bb=b; b=0;}
                if(bb>0 && a>0)
                {
                  max=Math.max(max,2*Math.min(a,bb));
                }
               
               
                a++;
            }
            else
            { 
               if(b==0) {aa=a; a=0;}
                   if(b>0 && aa>0)
                {
                    max=Math.max(max,2*Math.min(aa,b));
                }
               
               
                b++;
            }
        }

        //   if(nums[nums.length-1]==1)
        // {
        //     max= Math.max(max,2*Math.min(a,Math.max(bb,b)));
        // }

        // return Math.max(max,2*Math.min(Math.max(aa,a),b));

        return Math.max(max,2*Math.min(Math.max(aa,a),Math.max(bb,b)));
    */


    HashMap<Integer,Integer> map = new HashMap<>();
    int pre = 0;
    int max_size = 0;
    map.put(pre,-1);

    for(int i =0;i<nums.length;i++)
    {
        if(nums[i]==0)
        {
            pre = pre-1;
        }
        else
        {
            pre+=1;
        }
        if(map.containsKey(pre))
        {
            max_size=Math.max(max_size,i-map.get(pre));
        }
        else
        {
            map.put(pre,i);
        }
        
    }


    return max_size;
    }
}   