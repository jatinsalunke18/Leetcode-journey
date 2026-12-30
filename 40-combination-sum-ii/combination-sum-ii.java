class Solution {
    public void helper(int i,int[] nums,int target,List<Integer> temp,List<List<Integer>> ans){
        if(target==0){
            ans.add(new ArrayList<>(temp));
            return;
        }
        if(i==nums.length || target<0) return;
        temp.add(nums[i]);
        helper(i+1,nums,target-nums[i],temp,ans);
        temp.remove(temp.size()-1);
        while(i+1<nums.length && nums[i]==nums[i+1]) i++;
        helper(i+1,nums,target,temp,ans);
    }
    public List<List<Integer>> combinationSum2(int[] nums, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> temp = new ArrayList<>();
        Arrays.sort(nums);
        helper(0,nums,target,temp,ans);
        return ans;
    }
}