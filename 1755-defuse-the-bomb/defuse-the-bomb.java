class Solution {
    public int[] decrypt(int[] code, int k) {
        int n = code.length;
        int[] result = new int[code.length];
        int sum =0;
        if(k==0)
        {
            return result;
        }
        else if(k>0)
        {
            int left =1 ;
            int right = k;
          
            for(int i=left ;i<=right;i++)
            {
                sum+=code[i%n];

            }
            result[0]=sum;
            for(int i=1;i<code.length;i++)
            {
                sum-=code[(i+left-1)%n];
                sum +=code[(i+right)%n];
                result[i]=sum;
            }

            

        }
        else
        {
            int left =k;
            int right =-1;
            for(int i=left ;i<=right ;i++)
            {
                sum += code[(i+n)%n];
            }
            result[0]=sum;
            for(int i=1;i<code.length;i++)
            {
                sum-=code[(i+left-1+n)%n];
                sum +=code[(i+right+n)%n];
                result[i]=sum;
            }

        }

       return result;
    }
}