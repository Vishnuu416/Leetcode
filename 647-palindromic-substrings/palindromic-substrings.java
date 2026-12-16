class Solution {
    public int expandaroundcentre(String s,int left,int right)
    {
        int count =0;
        while(left>=0 && right<s.length() && s.charAt(left)==s.charAt(right))
        {
            left--;
            right++;
            count++;

        }
        return count;
        
    }
    public int countSubstrings(String s) {
        int totcount=0;
        for(int i=0;i<s.length();i++)
        {
           int odd = expandaroundcentre(s,i,i);
           int even =expandaroundcentre(s,i,i+1);
           totcount+=odd+even;

        }
        
        return totcount;

           




        
    }
}