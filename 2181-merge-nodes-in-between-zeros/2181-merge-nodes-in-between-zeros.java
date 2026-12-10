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
    public ListNode mergeNodes(ListNode head)
    {
        ListNode left = head;
        int sum =0;
        ListNode start = left;

        while(start.next!=null)
        {
            ListNode cur = start.next;
            sum+=cur.val;

            if(cur.val == 0)
            {
                left.val = sum;
                if(cur.next!=null)
              {  left.next = cur;
                left =cur;}
                
                sum=0;
            }

            start=cur;

        }

        left.next = null;
        return head;
    }
}