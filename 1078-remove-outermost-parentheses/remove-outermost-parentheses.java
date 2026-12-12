class Solution {
    public String removeOuterParentheses(String s) {
        int balance =0;
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<s.length();i++)
        {
            char ch = s.charAt(i);
            if(ch=='(')
            {
                if(balance>0)
                {
                    sb.append('(');
                }
                balance++;
            }
            else
            {
                balance--;
                if(balance>0)
                {
                    sb.append(')');
                }
            }
        }
        return sb.toString();
        
    }
}