class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        
        int m= nums1.length;
        int n = nums2.length;
        if(m>n)
        {
           return  findMedianSortedArrays(nums2,nums1);
        }
        int left=0;
        int right=nums1.length;
        while(left<=right)
        {

        int mid = left+(right-left)/2;
        int partition1=mid;
        int partition2= (n+m+1)/2 - partition1;
        int l1 = (partition1==0)?Integer.MIN_VALUE:nums1[partition1-1];
        int r1 = (partition1==m)?Integer.MAX_VALUE:nums1[partition1];
        int l2 = (partition2==0)?Integer.MIN_VALUE:nums2[partition2-1];
        int r2 = (partition2==n)?Integer.MAX_VALUE:nums2[partition2];
        int total = m+n;
        int median =0;
        if(l1<=r2 && l2<=r1)
        {
            if(total%2==1)
            {
                return Math.max(l1,l2);

            }
            else
            {
                return (double)(Math.max(l1,l2)+Math.min(r1,r2))/2.0;
            }

        }
        else if(l1>r2)
        {
            right = partition1-1;

        }
        else
            left = partition1+1;
       
        }
    
        return 0.0;


        
    }
}