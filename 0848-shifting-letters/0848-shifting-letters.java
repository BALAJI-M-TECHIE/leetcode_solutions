class Solution 
{
    public String shiftingLetters(String s, int[] shifts) 
    {
        

        // suffix sum 
        char[] arr = s.toCharArray();
        int len = s.length()-1;
        int suf = 0;
        for(int i =len;i>=0;i--)
        {
            suf+=shifts[i]%26;
            int add = suf%26;
            int fin =(arr[i]+add); 
            arr[i]=fin>122?(char)(96+(fin-122)):(char)fin;


        }

        return new String(arr);
    }

}