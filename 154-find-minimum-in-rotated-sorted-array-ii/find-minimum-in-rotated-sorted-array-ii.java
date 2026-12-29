class Solution {
    public int findMin(int[] nums) {
        int left =0;
        int right = nums.length-1;
        int min = Integer.MAX_VALUE;
      
        while(left<=right)
        {
            int mid = left+(right-left)/2;
            if(nums[mid]<min)
            {
                min = nums[mid];
            }
            if(nums[left]==nums[mid] && nums[mid]==nums[right])
            {
                left++;
                right--;
                continue;
            }
            
            if(nums[mid]>nums[right])
            {
                left = mid+1;
            }
            else if(nums[mid]<nums[right])
            {
                right =  mid;
            }
            else
            {
                right--;
            }
        }
        return min;

        
    }
}