/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {

           // THIS BELOW ITERATION IS TLE 
/*        for(int i =1;i<=n;i++)
        {
            if(isBadVersion(i))
            {
                return i;
            }
        }
return n;      */

// -- TRYING THE BINARY SEARCH TECHNIQUE

int l = 0;
int r = n;

while(l<=r)
{
    int mid = l+((r-l)/2);
    if(isBadVersion(mid))
    {
        r=mid-1;
    }
    else
    l=mid+1;
}


return l;
    }
}