class Solution {
    public void backtrack(int[]nums,int index,List<Integer>curr ,List<List<Integer>>ans)
    {
        if(index==nums.length)
        {
            ans.add(new ArrayList<>(curr));
            return;
        }
        curr.add(nums[index]);
        backtrack(nums,index+1,curr,ans);
        curr.remove(curr.size()-1);
        backtrack(nums,index+1,curr,ans);

    }
    public List<List<Integer>> subsets(int[] nums) {
        List<Integer>curr = new ArrayList<>();
        List<List<Integer>>ans = new ArrayList<>();
        backtrack(nums,0,curr,ans);
        return ans;
        
    }
}