class Solution {
    public void helper(int[] nums,boolean[] visited,List<Integer> temp,List<List<Integer>> ans){
        if(temp.size()==nums.length){
            ans.add(new ArrayList<>(temp));
            return;
        }
        for(int i=0;i<nums.length;i++){
            if(visited[i] || (i > 0 && nums[i] == nums[i-1] && !visited[i-1])) continue;

            if(!visited[i]){
                visited[i] = true;
                temp.add(nums[i]);
                helper(nums,visited,temp,ans);
                temp.remove(temp.size()-1);
                visited[i] = false;
            }
        }
    }

    public List<List<Integer>> permuteUnique(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> temp = new ArrayList<>();
        boolean visited[] = new boolean[nums.length];
        Arrays.sort(nums);
        helper(nums,visited, temp, ans);
        return ans;
    }
}