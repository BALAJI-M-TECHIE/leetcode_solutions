class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {

        int pref = 0;
        int res=0;
        HashMap<Integer,Integer> map = new HashMap<>();

        // MAP NUMS[I] -> INDEX (KEY : VALUES )
      //  map.put(0,-1);
        int len = nums.length;
       // if(goal ==0) return (len*(len+1))/2;
       int zero_cnt = 0;
        
        for(int i =0;i<len;i++)
        {
            pref+=nums[i];
            if(!map.containsKey(pref))
            map.put(pref,i);
            if(nums[i]==0)zero_cnt++;
            if(nums[i]==1  && goal == 0)
            {
                
                res+=(zero_cnt*(zero_cnt+1))/2;zero_cnt=0;
            }
           
          
            else if(pref == goal && goal!=0)
            {
                int left = (map.containsKey(0))?map.get(pref-goal):map.get(pref-goal+1);
                int right = map.get(pref-goal+1);
                res+=(right-left+1);

            }

            else if(pref>goal && goal!=0)
            {
                int left = map.get(pref-goal);
                int right = map.get(pref-goal+1);
                res+=(right-left);
            }
            
        }
        
        if(goal == 0){res+=(zero_cnt*(zero_cnt+1))/2;
        
        return res;} 
        return res;
    }
}