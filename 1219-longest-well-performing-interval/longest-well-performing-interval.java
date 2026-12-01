class Solution {
    public int longestWPI(int[] hours) {
      
        int prefixsum =0;
        int ans =0;
        HashMap<Integer,Integer>map = new HashMap<>();
        map.put(0,-1);
        for(int i=0;i<hours.length;i++)
        {
            if(hours[i]>8)
            {
                prefixsum+=1;
            }
            else
            {
                prefixsum+=-1;
            }
           if(prefixsum>0)
           {
                ans = i+1;
           
           }
           else if(map.containsKey(prefixsum-1))
           {
            ans = Math.max (ans,i-map.get(prefixsum-1));
           }
           map.putIfAbsent(prefixsum,i);
        }
                
    return ans;

        
    }
}