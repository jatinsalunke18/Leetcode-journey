class Solution {
    public void helper(boolean visited[],int nums[],List<Integer> temp,List<List<Integer>> ans){
        if(temp.size()==nums.length){
            ans.add(new ArrayList<>(temp));
            return;
        }
        for(int i=0;i<nums.length;i++){
            if(!visited[i]){
                temp.add(nums[i]);
                visited[i] = true;
                helper(visited,nums,temp,ans);
                visited[i] = false;
                temp.remove(temp.size()-1);
            }
        }
    }
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        boolean[] visited = new boolean[nums.length];
        helper(visited,nums,new ArrayList<>(),ans);
        return ans;
    }
}