class Solution {
    public int[] expandaroundcentre(String s,int left,int right)
    {
        while(left>=0 && right<s.length() && s.charAt(left)==s.charAt(right))
        {
            left--;
            right++;
        }
        return new int[]{left+1,right-1};
    }
    public String longestPalindrome(String s) {
        int maxlen =0;
        int start=0;
        for(int i=0;i<s.length();i++)
        {
            int odd[] = expandaroundcentre(s,i,i);
            int even[] = expandaroundcentre(s,i,i+1);
            int oddlen = odd[1]-odd[0]+1;
            int evenlen = even[1]-even[0]+1;
            if(maxlen<oddlen)
            {
                maxlen = oddlen;
                start = odd[0];
            }
            if(maxlen<evenlen)
            {
                maxlen = evenlen;
                start = even[0];
            }
           
        }
         return s.substring(start,start+maxlen);
    }
}