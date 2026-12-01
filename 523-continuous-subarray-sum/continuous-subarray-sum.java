class Solution {
    public boolean checkSubarraySum(int[] nums, int k) {
        HashMap<Integer,Integer>map = new HashMap<>();
        int length=0;
        int prefix=0;
        map.put(0,-1);
        for(int i=0;i<nums.length;i++)
        {
            prefix+=nums[i];
            if(map.containsKey(prefix%k))
            {
                length = i-map.get(prefix%k);
                if(length>=2)
                {
                    return true;
                }
            }
            else
            {
            
                map.put(prefix%k , i);
            }

            
            
        }
        return false;
        
    }
}