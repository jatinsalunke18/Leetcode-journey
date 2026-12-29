class Solution {
    public void helper(int i,int[] nums,List<Integer> temp,List<List<Integer>> ans){
        if(i>=nums.length){
            ans.add(new ArrayList<>(temp));
            return;
        }
        temp.add(nums[i]);
        helper(i+1,nums,temp,ans);
        while( i+1 <nums.length && nums[i] == nums[i+1]) i++;
        temp.remove(temp.size()-1);
        helper(i+1,nums,temp,ans);
    }
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> temp = new ArrayList<>();
        Arrays.sort(nums);
        helper(0,nums,temp,ans);
        return ans;
    }
}