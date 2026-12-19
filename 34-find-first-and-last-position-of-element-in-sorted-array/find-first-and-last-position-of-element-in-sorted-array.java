class Solution {
    public int[] searchRange(int[] nums, int target) {
        int left =0;
        int right = nums.length-1;
        int min =-1;
        int max = -1;
        while(left<=right)
        {
            int mid = left+(right-left)/2;
            if(nums[mid]==target)
            {
                min = mid;
                right = mid-1;
            }
            else if(nums[mid]>target)
            {
                 right = mid-1;

            }
            else
                 left = mid+1;
        }
         left =0;
         right = nums.length-1;
        while(left<=right)
        {
            int mid = left+(right-left)/2;
            if(nums[mid]==target)
            {
                max = mid;
                left = mid+1;
            }
            else if(nums[mid]>target)
            {
                 right = mid-1;

            }
            else
                 left = mid+1;
        }
        return new int[]{min,max};
        
        
    }
}