class Solution {
    public void helper(int i,int n,int open,int close,String temp,List<String> ans){
        if(temp.length()==2*n){
            ans.add(temp);
            return;
        }
        if(open>close) helper(i+1,n,open,close+1,temp+')',ans);
        if(open<n) helper(i+1,n,open+1,close,temp+'(',ans);
    }
    public List<String> generateParenthesis(int n) {
        List<String> ans = new ArrayList<>();
        helper(0,n,0,0,"",ans);
        return ans;
    }
}