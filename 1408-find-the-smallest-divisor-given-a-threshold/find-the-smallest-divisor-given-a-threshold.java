class Solution {
    public int calculatesum(int[]nums,int divisor)
    {
        int sum=0;
        for(int i=0;i<nums.length;i++)
        {
            sum+=Math.ceil((double)nums[i]/divisor);

        
        }
        return sum;
    }
    public int smallestDivisor(int[] nums, int threshold) {
        int  ans =0;
        int left =1;
        int max =0;
        for(int i=0;i<nums.length;i++)
        {
            if(max<nums[i])
            {
                max = nums[i];
            }
        }
        int right = max;
        while(left<=right)
        {
            int mid = left+(right-left)/2;
            if(calculatesum(nums,mid)<=threshold)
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