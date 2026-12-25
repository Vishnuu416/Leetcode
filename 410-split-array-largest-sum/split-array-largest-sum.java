class Solution {
    public boolean largestsum(int[]nums,int mid,int k)
    {
        int noofsubarrays=1;
        int sum=0;
        for(int i=0;i<nums.length;i++)
        {
            if(sum+nums[i]>mid)
            {
                noofsubarrays++;
                sum =nums[i];

            }
            else
            {
                sum+=nums[i];
            }
            
            
        }
        return noofsubarrays<=k;
    }
    public int splitArray(int[] nums, int k) {
        int left=0;
        int right =0;
        int sum =0;
        int max=0;
        int ans =0;

        for(int i=0;i<nums.length;i++)
        {

            max = Math.max(max,nums[i]);
            sum+=nums[i];

        }
        left=max;
        right = sum;
        while(left<=right)
        {
            int mid = left+(right-left)/2;
            if(largestsum(nums,mid,k))
            {
                ans=mid;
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