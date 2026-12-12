class Solution {
    public int longestSubarray(int[] nums, int limit) {
        
        Deque<Integer>dqmax = new ArrayDeque<>();
        Deque<Integer>dqmin = new ArrayDeque<>();
        int maxlength=0;
        int left =0;
        for(int right =0;right<nums.length;right++)
        {
            while(!dqmax.isEmpty() && nums[dqmax.peekLast()]<nums[right])
            {
                dqmax.pollLast();
            }
            dqmax.offerLast(right);
            while(!dqmin.isEmpty() && nums[dqmin.peekLast()]>nums[right])
            {
                dqmin.pollLast();
            }
            dqmin.offerLast(right);
           
            while(!dqmin.isEmpty() && !dqmax.isEmpty() && nums[dqmax.peekFirst()] - nums[dqmin.peekFirst()] > limit)
            {
                if(dqmax.peekFirst()==left)
                {
                    dqmax.pollFirst();
                }
                if(dqmin.peekFirst()==left)
                {
                    dqmin.pollFirst();
                }
                left++;
            }
            maxlength = Math.max(maxlength , right-left+1);
            
            
            }
            return maxlength;

    }
        }
    