class Solution 
{
    
    
    // NOTE DONT USE STATIC HERE , THAT WILL AFFECT THE NEXT UPCOMING TEST CASES : 
     String max_len = "";
    public String longestPalindrome(String s) 
    {

        // --> BRUTE SOLUTION : 
        // 2 LOOP + ALAYSING THE PALIDROME FROM THE BOTH TO MIDDLE CHECKING HERE WOULD TOOK O(N^3) 

        // --> OPTIMAL SOLUTION : 
        // 1 LOOP + CHECK PALINDROME FROM THE CENTRE OF A WORD AND GROW RIGHT AND LEFT FOR THE PALINDROME CHECK : 
        // HAVE TO HANDLE THE EVEN AND ODD SIZED PALIDNROME PROPERLY 
        // TOOK O(N^2) TIMES : 


        
        int len = s.length();
        for(int i =0;i<len;i++)
        {

            // --> check for the odd size palidnrome : 
            int l = i;
            int r = i;

            check_palin(s,l,r);


            //-->  check for the even size palindrome :
            int k = i; // left move 
            int j = i; // right move 

            // check at right first for matching then move pointer accordingly :
            if((i+1) < len && (s.charAt(i) == s.charAt(i+1)))  
            {
                k = i-1;
                j = i+2;
            }
            
            // check at left for matching then move pointers accordingly : 
            else if((i-1)>=0 && (s.charAt(i-1)==s.charAt(i)))
            {
                k=i-2;
                j=i+1;
            }

            check_palin(s,k,j);

            

         
        }

return max_len+"";
        
    }


    void check_palin(String s,int l,int r)
    {
        int len = s.length();
        while(l>=0 && r<len && (s.charAt(l)==s.charAt(r)) )
            {
                l--;
                r++;
            }

            if(l == -1 && r == len)
            {
                int lenn = max_len.length();
                int len_s = r;
                  if(lenn<len_s)
                  {
                    max_len = s.substring(0,len);
                  }
            }
           
            else if(l==-1) 
            {
                int lenn = max_len.length();
                int len_s = (r+l+1);
                  if(lenn<len_s)
                  {
                    max_len = s.substring(0,r);
                  }
            }
           
            else if(r == len)
            {
                int lenn = max_len.length();
                int len_s = (r-l-1);
                  if(lenn<len_s)
                  {
                    max_len = s.substring(l+1,r);
                  }

            }

            else
            {
               int lenn = max_len.length();
                int len_s = (r-l-1);
                  if(lenn<len_s)
                  {
                    max_len = s.substring(l+1,r);
                  } 
            }
           
    }
}