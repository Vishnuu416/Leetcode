class Solution {
    public int compress(char[] chars) {
        int write =0;
        int count =1;
        for(int i=1;i<chars.length;i++)
        {
            if(chars[i]==chars[i-1])
            {
                count++;

            }
            else
            {
                chars[write++]=chars[i-1];
                
                if(count>1)
                {
                    String num = String.valueOf(count);
                    for(int j=0;j<num.length();j++)
                    {                    
                        chars[write++]=num.charAt(j);
                    }
                }
                count =1;

            }
        }
        chars[write++]=chars[chars.length-1];
                
        if(count>1)
        {
        String num = String.valueOf(count);
        for(int i=0;i<num.length();i++)
        {                    
            chars[write++]=num.charAt(i);
        }
        }
    

        return write;

        
    }
}