class Solution {
    public int equalSubstring(String s, String t, int maxCost) {
        int length =0;
        int left=0;
        int cost =0;
        for(int right=0;right<s.length();right++)
        {
            cost+=Math.abs(s.charAt(right)-t.charAt(right));
            while(cost>maxCost)
            {
                cost-=Math.abs(s.charAt(left)-t.charAt(left));
                left++;
            }
            length = Math.max(length,right-left+1);

        }
        return length;   
    }
}