class Solution {
    public int maxTurbulenceSize(int[] arr) {
        int len = arr.length;
        if(len<2)
        return len;

         // USING STACK : 

         Stack<Character> sb = new Stack<>();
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
        
    }
}