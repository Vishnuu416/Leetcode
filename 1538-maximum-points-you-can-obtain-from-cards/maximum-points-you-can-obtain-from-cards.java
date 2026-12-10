class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int left =0;
        int minlength = cardPoints.length-k;
        int sum =0;
        int totsum =0;
        int minsum =Integer.MAX_VALUE;
        for(int i=0;i<cardPoints.length;i++)
        {
            totsum+=cardPoints[i];

        }
        for(int right =0;right<cardPoints.length;right++)
        {
            sum+=cardPoints[right];
            while((right-left+1)>minlength)
            {
                sum-=cardPoints[left];
                left++;
            }
            if(minlength==(right-left+1))
            {
                minsum = Math.min(minsum,sum);
            }
        }
        return totsum-minsum;



            
        
       
        
    }
}