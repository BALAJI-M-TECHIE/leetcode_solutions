class Solution {
    public int[] minOperations(String boxes) {

        //TRYING THE BRUTE FORCE : USING 2 LOOPS : 

        char[] box = boxes.toCharArray();

        int[] answer = new int[box.length];

        for(int i =0;i<box.length;i++)
        { int cnt = 0;
            for(int j = 0;j<box.length;j++)
            {
                if(i == j) continue;
                if(box[j] =='1')
                {
                    if(j>i)
                    cnt+=(j-i);
                    else
                    cnt+=(i-j);
                }


            }

            answer[i]=cnt;
        }

        return answer;
        
    }
}