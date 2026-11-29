class Solution {
    public int minSubarray(int[] nums, int p) {
        HashMap<Integer,Integer>map = new HashMap<>();
        long totalsum=0;
        long prefixsum=0;
        int cremainder =0;
        int length = Integer.MAX_VALUE;
        map.put(0,-1);
        for(int i=0;i<nums.length;i++)
        {
            totalsum+=nums[i];
        }
        int tremainder =(int) (totalsum%p);
        if(tremainder==0)
        {
            return 0;
        }
        for(int i=0;i<nums.length;i++)
        {
            prefixsum+=nums[i];
            cremainder = (int)(prefixsum%p);
            int premainder = ((cremainder-tremainder)+p)%p;
            if(map.containsKey(premainder))
            {
                
                length = Math.min(length,i-map.get(premainder));
            }
            map.put(cremainder,i);
        }
        if(length ==nums.length)
        {
            return -1;
        }
        return length;
        
}
}