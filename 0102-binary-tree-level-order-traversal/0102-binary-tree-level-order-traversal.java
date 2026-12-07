/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution 
{
    public List<List<Integer>> levelOrder(TreeNode root) 
    {
       Queue<TreeNode> q = new ArrayDeque<>();

        List<List<Integer>> res = new ArrayList<>();


       if(root!=null)q.offer(root);
       while(!q.isEmpty())
       {

        ArrayList<Integer> arr = new ArrayList<>();
        int len = q.size();
        for(int i =0;i<len;i++)
        {

            TreeNode cur = q.poll();  
            if(cur.left!=null)      
                q.add(cur.left);
            if(cur.right!=null) 
                q.add(cur.right);
            
            arr.add(cur.val);   
            
        }
        res.add(arr);
       
       }
       return res;

    }
}