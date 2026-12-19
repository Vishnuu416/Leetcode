class Solution {
    public int singleNonDuplicate(int[] nums) {
        int left =0;
        int right = nums.length-1;
        int firstocc =0;
        while(left<=right)
        {
            int mid = left+(right-left)/2;
            if(mid==0)
            {
                return nums[mid];
            }
            if(mid ==nums.length-1)
            {
                return nums[mid];
            }
            if(nums[mid]==nums[mid-1])
            {
                firstocc = mid-1;
            }
            else if(nums[mid]==nums[mid+1])
            {
                firstocc = mid;
            }
            else
            {
                return nums[mid];
            }
            if(firstocc%2==0)
            {
                left = mid+1;
            }
            else
            {
                right = mid-1;
            }

        }

        return -1;
    }
}