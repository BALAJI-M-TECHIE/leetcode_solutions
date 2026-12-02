class Solution
{
    public int subarraysDivByK(int[] nums, int k)
    { 
        int len = nums.length;
        HashMap<Integer,Integer> map = new HashMap<>();
        map.put(0,1);
        
        int prefix = 0;
        int count =0;

        for(int i = 0;i<len;i++)
        {
            prefix = prefix+nums[i];
            int mod =((prefix%k)<0)?(k+(prefix%k)):prefix%k;
           
            if(map.containsKey(mod))
            {
               count+=map.get(mod);
            }

                 map.put(mod,map.getOrDefault(mod,0)+1);
            
        }
        return count;
        
    }
}

