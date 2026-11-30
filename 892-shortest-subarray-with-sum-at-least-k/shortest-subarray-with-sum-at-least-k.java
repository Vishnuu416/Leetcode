class Solution {
    public int shortestSubarray(int[] nums, int k) {
        long[] prefix = new long[nums.length+1];
        int ans =Integer.MAX_VALUE;
        prefix[0]=nums[0];
        for(int i=0;i<nums.length;i++)
        {
            prefix[i+1] = prefix[i]+nums[i];
        }
        Deque<Integer>dq = new ArrayDeque<>();
        
        for(int i=0;i<=nums.length;i++)
        {
             while(!dq.isEmpty() && prefix[i]-k>=prefix[dq.peekFirst()])
             {
                ans = Math.min(ans,i-dq.pollFirst());
             }
             while(!dq.isEmpty() && prefix[dq.peekLast()]>=prefix[i])
             {
                    dq.pollLast();
             }
             dq.addLast(i);
        }
             if(ans==Integer.MAX_VALUE)
             {
                return -1;
             }
    
    return ans;
}
}