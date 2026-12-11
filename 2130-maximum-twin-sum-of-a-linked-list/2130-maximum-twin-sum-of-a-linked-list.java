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
    public int pairSum(ListNode head) 
    {
       int max_twinSum = 0;


       ArrayList<Integer> ar = new ArrayList<>();

        ListNode start = head;
       while(start!=null)
       {
            ar.add(start.val);
            start = start.next;
       }

       for(int i = 0;i<ar.size()/2;i++)
       {
            max_twinSum = Math.max(max_twinSum,(ar.get(i)+ar.get(ar.size()-1-i)));
       }

       return max_twinSum;
    }
}