class Solution 
{
    public String replaceDigits(String s) 
    {
        char[] arr = s.toCharArray();
        for(int i = 1;i<s.length();i+=2)
        {
            int num = (int)arr[i-1];
            int cur = num+(int)(arr[i]-'0');
            arr[i]= (char)cur;

        }

      return String.valueOf(arr);
    }
}