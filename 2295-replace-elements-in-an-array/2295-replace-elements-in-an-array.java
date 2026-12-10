class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {

// BRUTE FORCE : 
/*
        ArrayList<Integer> al = new ArrayList<>();

        for(int x : nums)
        {
            al.add(x);
        }

        for(int i = 0 ;i<operations.length;i++)
        {
            int z = operations[i][0];
            if(al.contains(z))
            {
                al.set(al.indexOf(z),operations[i][1]);
            }
        }

 
for(int i = 0;i<nums.length;i++)
{
    nums[i] = al.get(i);
}
        return nums;

        */


        //  USING HASHMAP : 
/* 
        HashMap<Integer,Integer> map = new HashMap<>();
        int mat = operations.length;
        for(int i =0;i<mat;i++)
        {
            int key = operations[i][0];
            int val = operations[i][1];

            if(map.containsKey(key))
            {
                map.put(val,map.remove(key));
            }
            else
            {
                map.put(val,key);
            }
        }


       for(int i = 0;i<nums.length;i++)
       {
         if(map.containsValue(nums[i]))
         {
            int num = -1;

            for(Integer key : map.keySet())
            {
                if(map.get(key) == nums[i])
                {
                    num = key;
                    break;
                }
            }

            nums[i] = num;
         }
       }
       return nums;


       */

       HashMap<Integer,Integer> map = new HashMap<>();
       for(int i = 0;i<nums.length;i++)
       {
        map.put(nums[i],i);
       }


     int mat = operations.length;
        for(int i =0;i<mat;i++)
        {
            int key = operations[i][0];
            int val = operations[i][1];

            if(map.containsKey(key))
            {
                map.put(val,map.remove(key));
            }
        }

        
        for(Integer x : map.keySet())
        {
            nums[map.get(x)] = x;
        }

        return nums;

    }
}