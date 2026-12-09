class Solution {
    public int minOperations(int[] nums, int x) {
        int totsum =0;
        for(int i=0;i<nums.length;i++)
        {
            totsum+=nums[i];
        }
        int left =0;
        int maxlength=0;
        int sum =0;
        if(totsum==x)
        {
            return nums.length;
        }
        if(x>totsum)
        {
            return -1;
        }

        for(int right =0;right<nums.length;right++)
        {
            sum+=nums[right];
            while(sum >(totsum-x))
            {
                sum -= nums[left];
                left++;
            }
            if(sum == totsum-x)
            {
                maxlength = Math.max(maxlength , right-left+1);
            }
        }
        if(maxlength==0)
        {
            return -1;
        }
        
        return (nums.length-maxlength);

        
    }
}