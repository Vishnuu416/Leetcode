class Solution {
    public boolean isvowel(char c)
    {
        if(c=='a'|| c=='e'||c=='i'||c=='o'||c=='u')
        {
            return true;
        }
        else
            return false;
    }
    public int maxVowels(String s, int k) {
        int left =0;
        int count =0;
        int max = Integer.MIN_VALUE;
        for(int right =0;right<s.length();right++)
        {
            char c = s.charAt(right);
            if(isvowel(c))
            {
                count++;
            }
            if(right-left+1==k)
            {
                max = Math.max(max,count);
                if(isvowel(s.charAt(left)))
                {
                    count--;
                }
                left++;
            }
        }
        return max;

        
    }
}