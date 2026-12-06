class Solution {
    public int longestSubarray(int[] nums) {
        int max = Integer.MIN_VALUE;
        int left =0;
        int nononecount =0;
        for(int right =0;right<nums.length;right++)
        {
            if(nums[right]!=1)
            {
                nononecount++;
            }
            while(nononecount>1)
            {
                if(nums[left]!=1)
                {
                    nononecount--;
                }
                left++;
            }
            max = Math.max(max,right-left+1-1);// -1 beacuses assusmes length when deleting
        }
        return max;
    }
}


































