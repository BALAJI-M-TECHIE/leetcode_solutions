class Solution {
    public int minPartitions(String n) {
        int res = Integer.MIN_VALUE;

        for(char x : n.toCharArray())
        {
            res = Math.max(res,Integer.valueOf(x+""));
        }
 return res;       
    }
}