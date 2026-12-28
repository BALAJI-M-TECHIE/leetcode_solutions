class Solution 
{
    public int longestWPI(int[] hours)
    {

        //  APPROACH 1 : TRIED ON THE GRAPH IDEALOGY : 
        HashMap<Integer,Integer> map = new HashMap<>();
        int pref = 0;
       map.put(pref,-1);
        int res = 0;
        for(int i =0;i<hours.length;i++)
        {
            if(hours[i] >8)
            {
                pref++;
            }
            else
            {
                pref--;
            }

            //int len = -1;
           if(pref>0)
            res = Math.max(res,i-(map.get(0)));
            else if(map.containsKey(pref-1))
            {
                res = Math.max(res,i-map.get(pref-1));
            }
            if(!map.containsKey(pref))
            map.put(pref,i);

           // res=Math.max(res,len);

           

        }

        return res;  
        


        //  APPROACH 2 : SLIDING WINDOW APPROACH WITH COUNT OF 2 VARIABLES : 

        // int pos =0;
        // int neg = 0 ;

        // for(int i =0;i<hours.length;i++)
        // {
        //     if(hours[i] >8)
        //     {
        //         pos++;
        //     }
        //     else
        //     {
        //         neg--;
        //     }


        // }

    }
}