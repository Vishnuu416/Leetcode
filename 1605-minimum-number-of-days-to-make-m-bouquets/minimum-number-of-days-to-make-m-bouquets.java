class Solution {
    public boolean canMakeBouquet(int[] bloomDay,int mid,int m,int k)
    {
        int bouquet=0;
        int consecutiveflowers=0;
        for(int i=0;i<bloomDay.length;i++)
        {
            if(bloomDay[i]<=mid)
            {
                consecutiveflowers++;
                if(consecutiveflowers==k)
                {
                    bouquet++;
                    consecutiveflowers=0;
                }
                
            }
            else
            {
                consecutiveflowers=0;
            }
        }
        return bouquet>=m;
    }
    public int minDays(int[] bloomDay, int m, int k) {
        if((long)m*k>bloomDay.length)
        {
            return -1;
        }
        int min =0;
        int max =0;
        for(int i=0;i<bloomDay.length;i++)
        {
            min = Math.min(min,bloomDay[i]);
            max = Math.max(max,bloomDay[i]);
        }
        int left =min;
        int right = max;
        int ans =0;
        while(left<=right)
        {
            int mid = left+(right-left)/2;
            if(canMakeBouquet(bloomDay,mid,m,k))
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