class Solution {
    public int maxConsecutiveAnswers(String answerKey, int k) {
        int left =0;
        int max =Integer.MIN_VALUE;
        int falsec = 0;
        int truec =0;
        for(int right =0;right<answerKey.length();right++)
        {
            if(answerKey.charAt(right)=='F')
            {
                falsec++;
            }
            else
            {
                truec++;
            }

            while(falsec>k && truec>k)
            {
               if(answerKey.charAt(left)=='F')
               {
                falsec--;
               }
               else
                truec--;
            left++;
            }

            max = Math.max(max,right-left+1);

        }
        return max;
        
    }
}