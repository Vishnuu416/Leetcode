class Solution {
    public boolean isPossible(int[] position,int mid,int m)
    {
        int count=1;
        int lastposition = position[0];
        for(int i=0;i<position.length;i++)
        {
            int distance = position[i]-lastposition;
            if(distance>=mid)
            {
                count++;
                lastposition = position[i];
            }
        }
        return count>=m;



        }
    
    public int maxDistance(int[] position, int m) {
        Arrays.sort(position);
        int left = 1;
        int right = position[position.length-1]-position[0];
        int ans =0;
        while(left<=right)
        {
            int mid = left+(right-left)/2;
            if(isPossible(position,mid,m))
            {
                ans = mid;
                left = mid+1;
            }
            else
            {
                right = mid-1;
            }
        }
        return ans;

        

        
    }
}