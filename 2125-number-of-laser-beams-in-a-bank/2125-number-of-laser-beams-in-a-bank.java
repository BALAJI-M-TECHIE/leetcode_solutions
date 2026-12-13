class Solution {
    public int numberOfBeams(String[] bank) {
        
        int count = 0;
        int prev = 0;
        for(int i = 0;i<bank.length;i++)
        {
            int beam = 0;
            char[] arr = bank[i].toCharArray();
            for(int j =0;j<arr.length;j++)
            {
                if(arr[j]=='1')
                {
                    beam++;
                }
            }

            if(prev!=0)
            {
                count+=(prev*beam);
            }
            if(beam>0)
            prev = beam;
        }
    return count;

    }
}