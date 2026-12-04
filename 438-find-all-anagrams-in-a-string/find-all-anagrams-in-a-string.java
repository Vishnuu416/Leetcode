class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        ArrayList<Integer>result = new ArrayList<>();
        int[] freq1 = new int[26];
        int[] freq2 = new int[26];
        for(int i=0;i<p.length();i++)
        {
            freq1[p.charAt(i)-'a']++;
        }
        int left =0;
        for(int right =0;right<s.length();right++)
        {
            freq2[s.charAt(right)-'a']++;
            if(right-left+1>=p.length())
            {

                if(Arrays.equals(freq1,freq2))
                {
                    result.add(left);

                }

                freq2[s.charAt(left)-'a']--;
                left++;
            }

        }
        return result;


        
    }
}