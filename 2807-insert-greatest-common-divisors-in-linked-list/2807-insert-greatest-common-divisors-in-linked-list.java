/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution 
{
    public ListNode insertGreatestCommonDivisors(ListNode head) 
    {
        ListNode left = head;
       if(left.next == null)
       {
        return head;
       }

       while(left.next!=null)
       {  
            ListNode right = left.next;
            int g = gcd(left.val,right.val);
            ListNode mid = new ListNode(g,right);
            //left.next(mid,right) ;
            left.next = mid;
         left = right;
       }

return head;
    }

    public int gcd(int a, int b)
    {
        while(b!=0)
        {
        int mod = a%b;
        a=b;
        b=mod;
        }

        return a;
    } 
}