class Solution {
    public String kthDistinct(String[] arr, int k) {

        HashMap<String,Integer> map= new HashMap<>();


        for(int i =0;i<arr.length;i++)
        {
            map.put(arr[i],map.getOrDefault(arr[i],0)+1);
        }

        int kk = 0;

        for(String x : arr)
        {
            if(map.get(x)==1)
            {
                kk++;
                if(kk == k)
                return x;
            }
        }
        return "";
    }
}