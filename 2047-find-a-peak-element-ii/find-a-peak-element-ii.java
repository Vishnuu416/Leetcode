class Solution {
    public int[] findPeakGrid(int[][] mat) {
        int left = 0;
        int right = mat[0].length-1;
        
        while(left<=right)
        {
            int midcol = left+(right-left)/2;
            int maxRow =0;
            for(int i=0;i<mat.length;i++)
            {
                if(mat[i][midcol]>mat[maxRow][midcol])
                {
                    maxRow = i;
                }
            }
            if(mat[0].length==1)
            {
                return new int[]{maxRow,0};
            }
            if(midcol>0 && midcol <mat[0].length-1)
            {
            if((mat[maxRow][midcol]>mat[maxRow][midcol-1]) &&(mat[maxRow][midcol]>mat[maxRow][midcol+1]) )
            {
                return new int[]{maxRow,midcol};
            }
            else if(mat[maxRow][midcol]<mat[maxRow][midcol-1])
            {
                right = midcol-1;
            }
            else
            {
                left = midcol+1;

            }
            }
            else if(midcol==0)
            {
                if(mat[maxRow][midcol]<mat[maxRow][midcol+1])
                {
                    left = midcol+1;
                }
                else
                {
                    return new int[]{maxRow,midcol};
                }

            }
            else
            {
                if(mat[maxRow][midcol]<mat[maxRow][midcol-1])
                {
                    right = midcol-1;
                }
                else
                {
                    return new int[]{maxRow,midcol};
                }
            }

        }
        return new int[]{-1,-1};
    }
}