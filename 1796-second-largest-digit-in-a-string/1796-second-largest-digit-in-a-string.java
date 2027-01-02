class Solution {
    public int secondHighest(String s) {

        int first = Integer.MIN_VALUE;
        int sec = Integer.MIN_VALUE;

        for(int i =0;i<s.length();i++)
        {
            int num = (int)s.charAt(i);
            if(num>=48 && num<=57)
            {
                num=num-48;
                if(first<num)
                {
                    sec = first;
                    first = num;
                }
                else if(sec<num && num!=first)
                {
                    sec = num;
                }
            }
        }
        
        if(sec == Integer.MIN_VALUE) return -1;
        return sec;
    }
}