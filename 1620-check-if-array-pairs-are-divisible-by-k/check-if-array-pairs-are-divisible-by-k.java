class Solution {
    public boolean canArrange(int[] arr, int k) {
        HashMap<Integer,Integer>map = new HashMap<>();
        int rem=0;
        int count =0;
        if(arr.length%2==1)
        {
            return false;
        }
        for(int i=0;i<arr.length;i++)
        {
             rem = (arr[i]%k+k)%k;
            map.put(rem,map.getOrDefault(rem,0)+1);
            
           
        }
        for(int i=0;i<arr.length;i++)
        {
            rem = (arr[i]%k+k)%k;
            if(map.get(rem)<=0)
            {
                continue;
            }
            else
            {
            if(map.getOrDefault((k-rem)%k,0)>0)
            {
                if(rem==(k-rem)%k)
                {
                    if(map.get(rem)<2)
                        return false;
                    else
                    {
                        map.put(rem,map.get(rem)-2);
                    }

                }
            

                map.put(rem,map.get(rem)-1);
                map.put((k-rem)%k,map.get((k-rem)%k)-1);
            }
            else
                return false;
            }
        }
        return true;
        
    }
}