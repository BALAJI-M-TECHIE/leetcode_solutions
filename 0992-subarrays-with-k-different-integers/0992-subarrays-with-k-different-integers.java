class Solution {
    public int subarraysWithKDistinct(int[] nums, int k) {

      // BRUTE USING 2 LOOP + EXTRA SPACE : 
      /*   
        int len = nums.length;
        int cnt = 0;
        for(int i=0;i<len;i++)
        {
            ArrayList<Integer> al = new ArrayList<>();
            int unique = 0;
            int subarr = 0;
            for(int j =i;j<len;j++)
            {
                if(!al.contains(nums[j]))
                {
                    unique++;    
                        if(unique>k)
                        {
                            cnt+=subarr;
                            break;
                        }
                    al.add(nums[j]); 
                }

                if(k == unique)
                {
                    subarr++;
                }
                    
            }
            if(k == unique)
            {
                cnt+=subarr;
            }
        }

        return cnt;
        */

        return dif(nums,k)-dif(nums,k-1);
        

    }

   // ANALYSE THE REASON WHY NOT USED THE ARRAYLIST AND USED MAP 
    static int dif(int[] arr, int k)
    {
        if(k<=0) return 0;
      // int unique = 0;
        int res = 0;

        //ArrayList<Integer> al = new ArrayList<>();
       // ArrayList<Integer> putting = new ArrayList<>();
       HashMap<Integer,Integer> map = new HashMap<>();   // num : index

        int i =0;
        int j =0;

        while(j<arr.length)
        {
            map.put(arr[j],map.getOrDefault(arr[j],0)+1);
                
            while(map.size()>k)
                {
                    // WONT WORK IN THIS EDGE CASE [1,2,1,3,4], k = 3
                    // int num = arr[i];
                    // i = map.get(num)+1;
                    // map.remove(num);

            /* TLE BECAUSE OF THE USAGE OF THE KEYSET EXTRA o(K) TIME TAKES 
                    int del_val= 100000;
                    int del_key = 100000;

                    for(int x : map.keySet())
                    {
                        // find the smallest occured index to remove : 
                        int val = map.get(x);
                        if(val<del_val)
                        {
                            del_val = val;
                            del_key = x;
                        }
                    }

                    i=del_val+1;
                    map.remove(del_key);

                */

                int num = arr[i];
                map.put(num,map.get(num)-1);

                if(map.get(num)==0)
                {
                    map.remove(num);
                }
                i++;  
                
                }
            res+=(j-i+1);
            j++;
        }
          
  return res;
    }
}