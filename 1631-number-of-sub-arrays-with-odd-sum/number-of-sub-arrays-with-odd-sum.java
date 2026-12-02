class Solution {
    public int numOfSubarrays(int[] arr) {
        HashMap<Integer,Integer>map =new HashMap<>();
        map.put(0,1);
        map.put(1,0);
        long prefixsum =0;
        long count =0;
        for(int i=0;i<arr.length;i++)
        {
            prefixsum+=arr[i];
            if(prefixsum%2==1)
            {
                count+=map.get(0);
            }
            else 
            {
                count+=map.get(1);
            }
            map.put((int)prefixsum%2 , map.getOrDefault((int)prefixsum%2,0)+1);

        }
        return (int)(count % 1000000007);
        
    }
}