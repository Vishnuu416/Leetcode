class Solution {
    public int calculatesum(int[] piles,int k)
    {
        int sum =0;
        for(int i=0;i<piles.length;i++)
        {
            sum += Math.ceil((double)piles[i]/k);
        }
        return sum;

    }
    public int minEatingSpeed(int[] piles, int h) {
        int left =0;
        int max =0;
        int ans =0;
        for(int i=0;i<piles.length;i++)
        {
            if(max<piles[i])
            {
                max = piles[i];
            }
        }
        int right = max;
        while(left<=right)
        {
            int mid = left+(right-left)/2;
            if(calculatesum(piles,mid)<=h)
            {
                ans = mid;
                right = mid-1;
            }
            else
            {
                left = mid+1;
            }

        }
        return ans;


        
    }
}