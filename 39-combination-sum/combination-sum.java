class Solution {
    public void helper(int i,int[] candidates,int target,List<Integer> temp,List<List<Integer>> ans){
        if(target==0){
            ans.add(new ArrayList<>(temp));
            return;
        }
        if(target<0 || i>=candidates.length) return;
        temp.add(candidates[i]);
        helper(i,candidates,target-candidates[i],temp,ans);
        temp.remove(temp.size()-1);
        helper(i+1,candidates,target,temp,ans);
    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> temp = new ArrayList<>();
        helper(0,candidates,target,temp,ans);
        return ans;
    }
}