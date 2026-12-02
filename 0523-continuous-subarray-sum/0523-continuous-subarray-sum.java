class Solution {
    public boolean checkSubarraySum(int[] nums, int k) {
        
        int len = nums.length;
        HashMap<Integer,Integer> map = new HashMap<>();
        map.put(0,-1);
        
        int prefix = 0;
        // checking continues 0,0,0,0 test case : 
         //int last_mod = 0;

        for(int i = 0;i<len;i++)
        {
            prefix = prefix+nums[i];
            int mod = prefix%k;
           
            if(map.containsKey(mod))
            {
                int sub_len = i - map.get(mod);
                if(sub_len>=2)
                {
                    return true;
                }

              
            }
            
            // if(last_mod !=mod)
            // {
            //      map.put(mod,i);
            // }
            
            //  last_mod = mod;

            //the above code can be modified as : 
            else 
            {
                 map.put(mod,i);
            }
        }
        return false;
        
    }
}