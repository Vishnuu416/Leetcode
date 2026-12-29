class Solution {
    public double myPow(double x, int n) {
        long power = n;
        if(power<0)
        {
            
            power = -power;
        }
        double ans = calculate(x,power);
        return (n<0)?1.0/ans:ans;
    }
    public double calculate(double x, long n)
    {
        if(n==0)
            return 1;
        double half = calculate(x,n/2);
        double result = half*half;
        if(n%2!=0)
        {
            return x*result;
        }
        else
        {
       
            return result;
        }
        
        
        
    }
}