class Solution {
    public String reverseWords(String s) {
        char[] result = s.toCharArray();
        int left =0;
        
        for(int right =0;right<s.length();right++)
        {
            if(result[right]==' ')
            {
                int last = right-1;
                while(left<last)
                {
                    
                    char temp = result[left];
                    result[left]=result[last];
                    result[last]=temp;
                    left++;
                    last--;
                
                }
                left = right+1;
            }
        }
            int last = s.length()-1;
            while(left<last)
            {
                char temp = result[left];
                result[left]=result[last];
                result[last]=temp;
                left++;
                last--;
                
            }


                                  
        
        return new String(result);
    }
}