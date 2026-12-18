class Solution {
    public int beautySum(String s) {
        
        int beauty =0;
       
        for(int i=0;i<s.length();i++)
        {
            
            int[] freq = new int[26];

            for(int j=i;j<s.length();j++)
            {
                 int maxfreq =0;
                int minfreq = Integer.MAX_VALUE;
                freq[s.charAt(j)-'a']++;
                for(int k=0;k<26;k++)
                {
                   
                    if(freq[k]>0)
                    {
                        maxfreq = Math.max(maxfreq,freq[k]);
                        minfreq = Math.min(minfreq,freq[k]);
                    }

                }
                beauty+=(maxfreq-minfreq);

            }
                

            
        }
            return beauty;
    }
}