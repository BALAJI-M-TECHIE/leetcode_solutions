class Solution {
    public int maxTurbulenceSize(int[] arr) {
        int len = arr.length;
        if(len<2)
        return len;

         // USING STACK : 

    /*     Stack<Character> sb = new Stack<>();
         int count =0;
         
         for(int i = 1;i<arr.length;i++)
         {
            if(arr[i-1]<arr[i] && (!sb.isEmpty() && sb.peek() == '>'))
            {
                sb.push('<');
            }
            else if(arr[i-1]>arr[i] && (!sb.isEmpty() && sb.peek() == '<'))
            {
                sb.push('>');
            }
            else
            {
                count=Math.max(count,sb.size());
                sb.clear();
                // if(arr[i-1]!=arr[i] && arr[i-1]<arr[i] )
                // {
                
                //     sb.push('<');
                // }
                // else if(arr[i-1]!=arr[i] && arr[i-1]>arr[i] )
                // {
                //     sb.push('>');
                // }

                  if( arr[i-1]<arr[i] )
                {
                
                    sb.push('<');
                }
                else if(arr[i-1]>arr[i] )
                {
                    sb.push('>');
                }
            }
         }

        count=Math.max(count,sb.size());
         return count+1;

         */



    // OPTIMAL WITHOUT THE STACK AND EXTRA SPACE ....    
        if(len ==2)
        {
            if(arr[0]==arr[1])
            return 1;
        }   
        boolean bool = true;
        for(int i =1;i<len;i++)
        {
            if(arr[i-1]!=arr[i])
            bool = false;
        }
        if(bool)
        return 1;

         int sign = -1;  // 0 means '<' and 1 means '>'
         int count = 0;
         int cur_sum = 1;
        for(int i = 1;i<len;i++)
        {
            
            // if(sign == -1)
            // {
            //     cur_sum++;
            //     if(arr[i-1]<arr[i])
            //     {
            //         sign = 0;
            //     }
            //     else if (arr[i-1]>arr[i])
            //     {
            //         sign = 1;
            //     }
            // }

            // else if(arr[i-1]!=arr[i])
            // {
                if(sign == 0 && arr[i-1]>arr[i])
                {
                    sign = 1;
                    cur_sum++;
                }
                else if(sign == 1 && arr[i-1]<arr[i]) 
                {
                    sign = 0;
                    cur_sum++;
                }
                else
                {
                    count=Math.max(cur_sum,count);
                    cur_sum=1;
                    cur_sum++;
                    if(arr[i-1]>arr[i])
                    {
                        sign = 1;
                    }
                    else if(arr[i-1]<arr[i])
                    sign = 0;
                    else
                    {
                        count=Math.max(cur_sum,count);
                        cur_sum=1;
                        sign = -1;
                    }

                }
            // }
        }

     count=Math.max(cur_sum,count);
     return count;

    }
}