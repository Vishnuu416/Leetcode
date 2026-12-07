class Solution {
    public int characterReplacement(String s, int k) {
        HashMap<Character,Integer>map = new HashMap<>();
        int maxfreq =0;
        int maxlength =0;
     
        int left =0;
        for(int right =0;right<s.length();right++)
        {
            char ch = s.charAt(right);
            int currentcount = map.getOrDefault(ch ,0)+1;
            map.put(ch , currentcount);
            maxfreq = Math.max(maxfreq,currentcount);

            while(right-left+1 - maxfreq>k)
            {
                
                char character = s.charAt(left);
                int currentc = map.getOrDefault(character,0)-1;
                 map.put(character , currentc);
                 left++;

            }
            maxlength = Math.max(maxlength , right-left+1);
        }
        return maxlength;

        
    }
}