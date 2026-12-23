class Solution {
    public boolean iscapable(int[]weights,int mid,int days)
    {
        int sum=0;
        int nextdays=1;
        for(int i=0;i<weights.length;i++)
        {
            
            if(sum+weights[i]>mid)
            {
                nextdays++;
                sum = weights[i];

            }
            else
            {
                sum+=weights[i];
            }
            
        }
        if(nextdays<=days)
        {
            return true;
        }
        return false;
    }
    public int shipWithinDays(int[] weights, int days) {
        int sum =0;
        int min =0;
        for(int i=0;i<weights.length;i++)
        {
            sum+=weights[i];
            min = Math.max(min,weights[i]);

        }
        int left =min;
        int right =sum;
        int ans =0;
        while(left<=right)
        {
            int mid = left+(right-left)/2;
            if(iscapable(weights,mid,days))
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