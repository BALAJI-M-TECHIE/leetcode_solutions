class Solution {
    public int countDigitOccurrences(int[] nums, int digit) 
    {
        String ele = Arrays.toString(nums);

        int cnt = 0;
        for(char x : ele.toCharArray())
        {
            if ( String.valueOf(digit).equals(x+""))
            cnt++;
        }

        return cnt;
    }
}